# Image Integrity Checker

A Groovy command-line tool that checks image file integrity and generates a batch file to remove broken images.

## Project Structure

```
src/
├── main/groovy/
│   ├── ImageIntegrityChecker.groovy    # Main application entry point
│   └── model/
│       ├── ValidationResult.groovy     # Image validation result model
│       └── ProcessingStatistics.groovy # Processing statistics model
└── test/groovy/
    └── model/
        ├── ValidationResultTest.groovy
        └── ProcessingStatisticsTest.groovy
```

## Building and Running

### Prerequisites
- Java 8 or higher
- Gradle (or use the wrapper)

### Build
```bash
./gradlew build
```

### Run Tests
```bash
./gradlew test
```

### Run Application
```bash
./gradlew runApp
```

## Development

This project uses:
- Groovy 4.0.15
- Spock Framework for testing
- Gradle for build management