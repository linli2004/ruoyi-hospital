import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SchemaAdditiveMigrator {

    private static final Pattern CREATE_TABLE = Pattern.compile(
            "(?is)^\\s*CREATE\\s+TABLE\\s+`?([a-zA-Z0-9_]+)`?\\s*\\((.*)\\)\\s*ENGINE\\s*=.*$");

    public static void main(String[] args) throws Exception {
        if (args.length != 4) {
            System.err.println("Usage: java SchemaAdditiveMigrator <jdbcUrl> <username> <password> <scriptPath>");
            System.exit(2);
        }

        String jdbcUrl = args[0];
        String username = args[1];
        String password = args[2];
        Path script = Path.of(args[3]);

        List<TableDef> tables = parseCreateTables(script);
        int createdTables = 0;
        int addedColumns = 0;

        try (Connection connection = DriverManager.getConnection(jdbcUrl, username, password);
             Statement statement = connection.createStatement()) {
            DatabaseMetaData metaData = connection.getMetaData();
            for (TableDef table : tables) {
                if (!tableExists(metaData, table.name)) {
                    statement.execute(table.createSql);
                    createdTables++;
                    continue;
                }
                Set<String> existing = existingColumns(statement, table.name);
                for (ColumnDef column : table.columns) {
                    if (existing.contains(column.name.toLowerCase(Locale.ROOT))) {
                        continue;
                    }
                    String definition = sanitizeAddColumnDefinition(column.definition);
                    statement.execute("ALTER TABLE `" + table.name + "` ADD COLUMN " + definition);
                    addedColumns++;
                }
            }
        }

        System.out.println("Schema additive migration complete. tables=" + tables.size()
                + ", createdTables=" + createdTables + ", addedColumns=" + addedColumns);
    }

    private static List<TableDef> parseCreateTables(Path script) throws Exception {
        String sql = Files.readString(script, StandardCharsets.UTF_8);
        String[] statements = sql.split(";");
        List<TableDef> tables = new ArrayList<>();
        for (String raw : statements) {
            String statement = raw.trim();
            if (!statement.toUpperCase(Locale.ROOT).startsWith("CREATE TABLE")) {
                continue;
            }
            Matcher matcher = CREATE_TABLE.matcher(statement);
            if (!matcher.matches()) {
                continue;
            }
            String tableName = matcher.group(1);
            String body = matcher.group(2);
            List<ColumnDef> columns = parseColumns(body);
            tables.add(new TableDef(tableName, statement, columns));
        }
        return tables;
    }

    private static List<ColumnDef> parseColumns(String body) {
        List<ColumnDef> columns = new ArrayList<>();
        for (String rawLine : body.split("\\R")) {
            String line = rawLine.trim();
            if (!line.startsWith("`")) {
                continue;
            }
            int endName = line.indexOf('`', 1);
            if (endName < 0) {
                continue;
            }
            String name = line.substring(1, endName);
            String definition = line;
            if (definition.endsWith(",")) {
                definition = definition.substring(0, definition.length() - 1).trim();
            }
            columns.add(new ColumnDef(name, definition));
        }
        return columns;
    }

    private static boolean tableExists(DatabaseMetaData metaData, String tableName) throws SQLException {
        try (ResultSet rs = metaData.getTables(null, null, tableName, new String[]{"TABLE"})) {
            if (rs.next()) {
                return true;
            }
        }
        try (ResultSet rs = metaData.getTables(null, null, tableName.toUpperCase(Locale.ROOT), new String[]{"TABLE"})) {
            return rs.next();
        }
    }

    private static Set<String> existingColumns(Statement statement, String tableName) throws SQLException {
        Set<String> columns = new HashSet<>();
        try (ResultSet rs = statement.executeQuery("SHOW COLUMNS FROM `" + tableName + "`")) {
            while (rs.next()) {
                columns.add(rs.getString("Field").toLowerCase(Locale.ROOT));
            }
        }
        return columns;
    }

    private static String sanitizeAddColumnDefinition(String definition) {
        String sanitized = definition.replaceAll("(?i)\\s+NOT\\s+NULL\\s+AUTO_INCREMENT", "");
        sanitized = sanitized.replaceAll("(?i)\\s+AUTO_INCREMENT", "");
        return sanitized;
    }

    private record TableDef(String name, String createSql, List<ColumnDef> columns) {
    }

    private record ColumnDef(String name, String definition) {
    }
}
