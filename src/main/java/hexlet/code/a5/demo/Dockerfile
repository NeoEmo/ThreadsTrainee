# Более-менее чистый Dockerfile
#FROM gradle:9.9.1-jdk25-alpine AS build
#WORKDIR /home/gradle/app
#
#COPY --chown=gradle:gradle gradlew settings.gradle.kts build.gradle.kts ./
#COPY --chown=gradle:gradle gradle ./gradle
#RUN ./gradlew --no-daemon dependencies
#
#COPY --chown=gradle:gradle src ./src
#RUN ./gradlew --no-daemon bootJar -x test
#
#FROM eclipse-temurin:25-jre AS runtime
#RUN groupadd -r app && useradd -r -g app app
#WORKDIR /app
#
#COPY --from=build --chown=app:app /home/gradle/app/build/libs/*.jar /app/app.jar
#EXPOSE 8080
#CMD ["java", "-jar", "app.jar"]
#STOPSIGNAL SIGTERM

FROM eclipse-temurin:25-jdk AS build
WORKDIR /app
COPY . .
RUN chmod +x gradlew && ./gradlew bootJar --no-daemon

FROM eclipse-temurin:25-jre
WORKDIR /app
COPY --from=build /app/build/libs/*.jar app.jar
EXPOSE 8080
RUN useradd -r -u 1001 appuser
USER appuser
CMD ["java", "-jar", "app.jar"]