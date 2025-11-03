jaFROM openjdk:17
WORKDIR /app

# Copy the fat JAR file
COPY . .

# Expose the service port
EXPOSE 8080

# Run the JAR file
ENTRYPOINT ["java", "-jar", "/app/target/3ING-SOAPTP-1.0-SNAPSHOT.jar"]
