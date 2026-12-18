# Unit Converter

A beginner-friendly Java Maven command-line project for the OEE team DevOps activity.

## Conversions
- Meter to Kilometer
- Kilometer to Meter
- Kilogram to Gram
- Gram to Kilogram

## Technology
Java 17, Maven, JUnit 5, Eclipse, GitHub, GitHub Actions, Docker, Docker Hub.

## Run in Eclipse
1. Import this folder using **File > Import > Maven > Existing Maven Projects**.
2. Select the project's `pom.xml` and finish.
3. Right-click `UnitConverter.java` and choose **Run As > Java Application**.

## Build and test from terminal
```bash
mvn clean package
```

## Run the packaged application
```bash
java -jar target/unit-converter.jar
```

## Docker
Build:
```bash
docker build -t unit-converter:latest .
```

Run interactively:
```bash
docker run -it --rm unit-converter:latest
```

## GitHub Actions and Docker Hub
The workflow in `.github/workflows/docker.yml` runs on pushes to `main` (including PR merge commits).
Add repository Actions secrets:
- `DOCKERHUB_USERNAME`: Docker Hub username
- `DOCKERHUB_TOKEN`: Docker Hub access token with read/write permission

The workflow runs Maven tests and pushes `latest` plus the GitHub run-number tag to Docker Hub.

all done!!!!!
