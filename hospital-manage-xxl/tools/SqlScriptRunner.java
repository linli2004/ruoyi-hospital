import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class SqlScriptRunner {

    public static void main(String[] args) throws Exception {
        if (args.length != 4) {
            System.err.println("Usage: java -cp <mysql-jdbc.jar> SqlScriptRunner <jdbcUrl> <username> <password> <scriptPath>");
            System.exit(2);
        }

        String jdbcUrl = args[0];
        String username = args[1];
        String password = args[2];
        Path scriptPath = Path.of(args[3]);

        runScript(jdbcUrl, username, password, scriptPath);
        System.out.println("SQL script executed successfully: " + scriptPath);
    }

    private static void runScript(String jdbcUrl, String username, String password, Path scriptPath)
            throws SQLException, IOException {
        try (Connection connection = DriverManager.getConnection(jdbcUrl, username, password);
             Statement statement = connection.createStatement();
             BufferedReader reader = Files.newBufferedReader(scriptPath, StandardCharsets.UTF_8)) {

            StringBuilder sqlBuffer = new StringBuilder();
            String line;
            int statementCount = 0;
            while ((line = reader.readLine()) != null) {
                String trimmed = line.trim();
                if (trimmed.isEmpty() || trimmed.startsWith("--")) {
                    continue;
                }

                sqlBuffer.append(line).append('\n');
                if (trimmed.endsWith(";")) {
                    String sql = sqlBuffer.toString().trim();
                    if (sql.endsWith(";")) {
                        sql = sql.substring(0, sql.length() - 1);
                    }
                    if (!sql.isEmpty()) {
                        statement.execute(sql);
                        statementCount++;
                    }
                    sqlBuffer.setLength(0);
                }
            }

            String tailSql = sqlBuffer.toString().trim();
            if (!tailSql.isEmpty()) {
                statement.execute(tailSql);
                statementCount++;
            }

            System.out.println("Executed SQL statements: " + statementCount);
        }
    }
}
