# Use Eclipse Temurin JDK 17 (same as your local setup)
FROM eclipse-temurin:17-jdk

# Set working directory inside container
WORKDIR /app

# Copy the built JAR from target folder
COPY target/interest-calculator-1.0.jar app.jar

# Run the Interest Calculator application
CMD ["java", "-jar", "app.jar"]
