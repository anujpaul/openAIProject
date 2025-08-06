# Use official OpenJDK base image
FROM openjdk:17-jdk-slim

# Set environment variables
ENV SPRING_OUTPUT_ANSI_ENABLED=ALWAYS \
    JAVA_OPTS="" \
    OPENAI_API_KEY=""

# Set the working directory
WORKDIR /app

# Copy the JAR file into the container
COPY target/openAIProject-0.0.1-SNAPSHOT.jar app.jar

# Expose the port your app runs on
EXPOSE 8081

# Run the application with the OpenAI API key passed securely
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -Dspring.ai.openai.api-key=${OPENAI_API_KEY} -jar app.jar"]
