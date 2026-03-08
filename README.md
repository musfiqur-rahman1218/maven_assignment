# Maven String Processor Assignment

A robust, enterprise-grade console application built with Java 17 and Apache Maven. This application demonstrates idiomatic project structuring, dependency management, unit testing, and JAR packaging execution.

## 📌 Features

- **Standardized Build Lifecycle**: Managed thoroughly via Maven (`clean`, `test`, `package`).
- **Dependency Integration**: Utilizes industry-standard Apache Commons libraries for text and cryptographic manipulation.
- **Unit Testing Suite**: Features comprehensive validation using **JUnit 5** to ensure deterministic outputs.
- **Standalone Execution (Bonus)**: Incorporates the `maven-shade-plugin` to construct a fully encapsulated, executable Fat JAR.

---

## 🏗️ Architecture & Stack

### Technologies
- **Java Platform**: OpenJDK 17 (LTS)
- **Build System**: Apache Maven 3.9+
- **Test Framework**: JUnit 5 Jupiter (`org.junit.jupiter:junit-jupiter-engine:5.10.0`)

### Core Dependencies
- **Apache Commons Lang (`org.apache.commons:commons-lang3:3.13.0`)**: Streamlines robust string manipulation (Capitalization).
- **Apache Commons Codec (`commons-codec:commons-codec:1.16.0`)**: Provides secure checksum algorithms (MD5 Hex Generation).

---

## 📂 Project Structure

```text
.
├── src/
│   ├── main/java/com/smu/mscda/
│   │   ├── App.java                # Main execution entry point
│   │   └── StringProcessor.java    # Core business logic / utility module
│   └── test/java/com/smu/mscda/
│       └── StringProcessorTest.java# JUnit 5 validation suite
├── target/                         # Generated artifacts (ignored in git)
├── pom.xml                         # Project Object Model configuration
├── .gitignore                      # Version control exclusions
└── README.md                       # Project documentation
```

---

## 🚀 Getting Started

### 1. Build and Test
To compile the source code, execute the JUnit testing suite, and package the application artifacts, execute the following from the repository root:

```bash
mvn clean package
```
*Note: This will automatically generate the standard build components as well as the shaded Fat JAR in the `/target` directory.*

### 2. Standalone Execution (Standard Classpath)
To execute the application using the compiled classes along with its dependency tree:

```bash
java -cp "target/classes;target/dependency/*" com.smu.mscda.App
```

### 3. Executable Fat JAR Execution (Completed Bonus Requirement)
The artifact has been configured to build an all-in-one shaded JAR, eliminating the need to specify external classpaths manually. 

```bash
java -jar target/MavenAssingment-1.0-SNAPSHOT.jar
```

---

## 💻 Expected Output

Upon executing the application, you will be prompted to input a standard lower-case string. The application will compute and return the text capitalized alongside its MD5 hash equivalent.

```text
=== String Processor ===
Please enter a lower-case string: hello

--- Results ---
Original Input : hello
Capitalized    : Hello
MD5 Hex        : 5d41402abc4b2a76b9719d911017c592
```

---

## 📸 Assignment Artifacts
All assignment requirements have been documented visually. Please refer to **`Assignment_Screenshots.pdf`** located in the root directory for verifiable proof of:
1. Successful `mvn clean package` build logs.
2. Verified JUnit 5 Test executions.
3. Standard program runtime output.
4. Standalone Bonus Fat JAR runtime output.
