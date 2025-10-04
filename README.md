text
# KafkaDemo

KafkaDemo is a Java project demonstrating the fundamentals of Apache Kafka for real-time data streaming and messaging. It showcases the basic implementation of Kafka Producer and Consumer using a simple and modular architecture.

## Features

- Kafka Producer to publish messages to Kafka topics
- Kafka Consumer to subscribe and process messages from topics
- Configuration-driven setup using `application.properties`
- Basic message serialization and deserialization
- Easily extensible template for Kafka-based applications

## Prerequisites

- Java 11 or higher installed
- Apache Kafka broker running locally or remotely
- Maven for building and managing dependencies

## Getting Started

### Clone the Repository

git clone https://github.com/gourav-pal/KafkaDemo.git
cd KafkaDemo

text

### Build the Project

mvn clean install

text

### Configure Kafka Properties

Edit the `src/main/resources/application.properties` file to specify your Kafka broker address and topic names.

### Run the Producer

Send messages to Kafka topics using:

mvn exec:java -Dexec.mainClass="com.yourpackage.KafkaProducerExample"

text

### Run the Consumer

Receive messages from Kafka topics using:

mvn exec:java -Dexec.mainClass="com.yourpackage.KafkaConsumerExample"

text

*Replace `com.yourpackage` with your actual package path.*

## Project Structure

KafkaDemo/
├─ src/
│ ├─ main/
│ │ ├─ java/
│ │ │ └─ com/yourpackage/
│ │ │ ├─ KafkaProducerExample.java
│ │ │ └─ KafkaConsumerExample.java
│ │ └─ resources/
│ │ └─ application.properties
├─ pom.xml
└─ README.md

text

## Contributing

Contributions and suggestions are welcome. Please fork the repository and submit a pull request.

## License

This project is licensed under the MIT License.
