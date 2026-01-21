# Use a base image with Java 17 and Maven installed
FROM maven:3.9.6-eclipse-temurin-17 AS build

# Set the working directory inside the container
WORKDIR /app

# Copy the pom.xml and source code
COPY pom.xml .
COPY src ./src

# Clean and package the project (skipping tests to speed up the build)
RUN mvn clean package -DskipTests

# Define the entry point to run the tests
ENTRYPOINT ["mvn", "test"]
