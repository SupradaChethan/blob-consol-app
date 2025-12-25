# Blob Console App

A Java console application for managing Azure Blob Storage operations, including copying blobs between containers and managing metadata.

## Features

- Copy blobs between Azure Storage containers
- Set custom metadata on blobs
- Server-side async copy operations

## Prerequisites

- Java 17 or higher
- Maven 3.6 or higher
- Azure Storage Account with connection string

## Dependencies

- Azure Storage Blob SDK (12.25.1)
- JUnit 4.13.2 (for testing)

## Setup

1. Clone the repository
2. Update the connection string in `App.java`:
   ```java
   String connectionString = "Your Azure Blob Storage connection string here";
   ```
3. Configure the source and destination containers as needed

## Build

Build the project using Maven:

```bash
mvn clean package
```

## Run

Execute the application:

```bash
mvn exec:java -Dexec.mainClass="com.example.app.App"
```

Or run the compiled JAR:

```bash
java -jar target/blob-console-app-1.0-SNAPSHOT.jar
```

## Configuration

Modify the following variables in `App.java` to match your environment:

- `connectionString`: Your Azure Blob Storage connection string
- `sourceContainer`: Name of the source container
- `destinationContainer`: Name of the destination container
- `sourceFile`: Name of the blob to copy
- `destinationFile`: Name for the copied blob

## Project Structure

```
blob-console-app/
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── example/
│                   └── app/
│                       └── App.java
├── pom.xml
└── README.md
```

## License

This project is a demonstration application for Azure Blob Storage operations.
# blob-consol-app
