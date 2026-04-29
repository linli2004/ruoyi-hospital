FROM maven:3.9-eclipse-temurin-17 AS build

WORKDIR /workspace
COPY . .

RUN mvn -Dmaven.repo.local=/workspace/hospital-manage-xxl/.m2/repository -pl xxl-rpc-core -am -DskipTests install
RUN cd hospital-manage-xxl && mvn -s settings-local.xml -pl hospital-manage-xxl-server -am -DskipTests package

FROM eclipse-temurin:17-jre

WORKDIR /app
COPY --from=build /workspace/hospital-manage-xxl/hospital-manage-xxl-server/target/hospital-manage-xxl-server-2026.01-SNAPSHOT.jar /app/app.jar

EXPOSE 8090 7080
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
