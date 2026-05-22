# impact-cli

A small personalized Java command-line application built for my impact.com Java Software Engineer Co-op application.

## About

This project was created after carefully reading the impact.com job posting. The posting asked applicants to create a personalized Java CLI using a library such as picocli that prints the company name.

I built this project locally using Java, Maven, and picocli to demonstrate initiative, command-line development, and Java application structure.

---

## Features

- Built using Java and picocli
- Command-line interface with help and version support
- Personalized application output
- Executable JAR generation using Maven
- Clean CLI structure and argument handling

---

## Technologies Used

- Java 17
- Maven
- picocli
- Git & GitHub

---

## Project Structure

```text
impact-cli/
├── pom.xml
├── README.md
└── src/
    └── main/
        └── java/
            └── com/
                └── parvesh/
                    └── ImpactCli.java



# Commands to Run

## 1. Clone the Repository

```bash
git clone https://github.com/parveshydv/impact-cli.git
```

---

## 2. Navigate Into Project Folder

```bash
cd impact-cli
```

---

## 3. Build the Project

```bash
mvn clean package
```

Expected output:

```text
BUILD SUCCESS
```

---

## 4. Run the CLI

### Basic Command

```bash
java -jar target/impact-cli-1.0.0.jar
```

Output:

```text
impact.com
```

---

### Personalized Command

```bash
java -jar target/impact-cli-1.0.0.jar --name
```

Output:

```text
impact.com
Built by Parvesh Yadav for the Java Software Engineer Co-op application.
```

---

### Help Command

```bash
java -jar target/impact-cli-1.0.0.jar --help
```

---

## Screenshot

![CLI Output](screenshots/cli-output.png)
---

### Version Command

```bash
java -jar target/impact-cli-1.0.0.jar --version
```

---



## Author

Parvesh Yadav  
University of Victoria  
Bachelor of Computer Science, Minor in Business  

GitHub: https://github.com/parveshydv
