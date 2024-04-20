# Use a specific base image
FROM openjdk:17

# Copy the jar file
COPY build/libs/votify-0.0.1-SNAPSHOT.jar app.jar

# Expose multiple ports
EXPOSE 8080 8443 5432

# Command to run the application
ENTRYPOINT ["java", "-jar", "/app.jar"]
