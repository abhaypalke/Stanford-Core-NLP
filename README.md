# Stanford CoreNLP with Spring Boot

A learning project built with **Java, Spring Boot, and Stanford CoreNLP** to explore and understand Natural Language Processing (NLP) concepts through practical implementation.

The project integrates **Stanford CoreNLP 4.5.10** into a Spring Boot application and provides a foundation for experimenting with different NLP techniques.

## 🚀 Tech Stack

* **Java 17**
* **Spring Boot**
* **Stanford CoreNLP 4.5.10**
* **Maven**
* **Lombok**

## 🧠 About Stanford CoreNLP

[Stanford CoreNLP](https://stanfordnlp.github.io/CoreNLP/) is a Java-based NLP toolkit that provides a collection of tools for processing and analyzing natural language text.

It can be used for tasks such as:

* Tokenization
* Sentence splitting
* Part-of-speech (POS) tagging
* Named Entity Recognition (NER)
* Lemmatization
* Dependency parsing
* Constituency parsing
* Sentiment analysis
* Coreference resolution

## 📁 Project Structure

```text
Stanford-Core-NLP/
├── .mvn/
│   └── wrapper/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/example/standford/
│   └── test/
│       └── java/
│           └── com/example/standford/
├── .gitattributes
├── .gitignore
├── mvnw
├── mvnw.cmd
└── pom.xml
```

## ⚙️ Requirements

Before running the project, make sure you have:

* Java 17 or higher
* Maven 3.8+ (optional because Maven Wrapper is included)
* Git

## 📥 Installation

Clone the repository:

```bash
git clone https://github.com/abhaypalke/Stanford-Core-NLP.git
```

Navigate into the project:

```bash
cd Stanford-Core-NLP
```

## ▶️ Running the Application

Using Maven Wrapper:

### Linux / macOS

```bash
./mvnw spring-boot:run
```

### Windows

```bash
mvnw.cmd spring-boot:run
```

Or, if Maven is installed:

```bash
mvn spring-boot:run
```

## 🔨 Build the Project

Linux / macOS:

```bash
./mvnw clean package
```

Windows:

```bash
mvnw.cmd clean package
```

The generated JAR will be available in the `target/` directory.

## 📦 Dependencies

The project uses the following major dependencies:

| Dependency       | Version                |
| ---------------- | ---------------------- |
| Java             | 17                     |
| Spring Boot      | 4.1.0                  |
| Stanford CoreNLP | 4.5.10                 |
| Lombok           | Managed by Spring Boot |

The project also includes the Stanford CoreNLP **models** dependency required for NLP processing.

## 🔬 Learning Goals

This project is intended as a practical learning environment for understanding how NLP can be integrated into a Java/Spring Boot application.

Potential areas to explore include:

1. Text tokenization
2. Sentence detection
3. POS tagging
4. Named Entity Recognition
5. Lemmatization
6. Sentiment analysis
7. Dependency parsing
8. Building REST APIs around NLP functionality

## 📚 Resources

* [Stanford CoreNLP Documentation](https://stanfordnlp.github.io/CoreNLP/)
* [Stanford NLP](https://nlp.stanford.edu/)
* [Spring Boot Documentation](https://spring.io/projects/spring-boot)

## 🤝 Contributing

Contributions, suggestions, and improvements are welcome.

1. Fork the repository
2. Create a new branch

```bash
git checkout -b feature/your-feature
```

3. Make your changes
4. Commit your changes

```bash
git commit -m "Add your feature"
```

5. Push the branch

```bash
git push origin feature/your-feature
```

6. Open a Pull Request

## 📄 License

This project is intended for learning and experimentation with Natural Language Processing and Java/Spring Boot.
