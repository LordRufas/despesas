# Use a lightweight OpenJDK image
FROM openjdk:25-jdk-slim

# Set a working directory inside the container
WORKDIR /app

# Copy your JAR file into the container
COPY target/myapp.jar app.jar

# Expose the port Spring Boot runs on
EXPOSE 8080

# Command to run the application
ENTRYPOINT ["java", "-jar", "app.jar"]


##FROM openjdk:17-jdk-slim	Base image with Java 17 (lightweight version).
##WORKDIR /app	Sets the working directory inside the container.
##COPY target/myapp.jar app.jar	Copies your built JAR file into the image.
##EXPOSE 8080	Declares that the app listens on port 8080 (for networking clarity).
##ENTRYPOINT ["java", "-jar", "app.jar"]	Starts your Spring Boot app when the container runs.