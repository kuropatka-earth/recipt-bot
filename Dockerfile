FROM openjdk:11-jre-slim

WORKDIR /app

COPY target/recipe-bot-1.0-SNAPSHOT-jar-with-dependencies.jar /app/recipe-bot.jar

CMD ["java", "-jar", "/app/recipe-bot.jar"]
