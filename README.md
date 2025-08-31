# Systems Integration Course Project (SS)

[![Java](https://img.shields.io/badge/Java-1.8-orange.svg)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-2.7.0-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![Maven](https://img.shields.io/badge/Maven-3.x-blue.svg)](https://maven.apache.org/)
[![JAX-WS](https://img.shields.io/badge/JAX--WS-2.3.5-yellow.svg)](https://javaee.github.io/metro-jax-ws/)
[![Jersey](https://img.shields.io/badge/Jersey-2.35-purple.svg)](https://eclipse-ee4j.github.io/jersey/)

A comprehensive university project demonstrating various **Systems Integration** technologies and frameworks, including **Spring Boot**, **JAX-WS Web Services**, **RESTful APIs**, **XML processing**, and **Enterprise Java** applications.

## 🚀 Project Overview

This repository contains 6 practical exercises that showcase different aspects of modern enterprise Java development and systems integration:

- **XML Processing & Validation** with JAXB
- **SOAP Web Services** development and consumption
- **RESTful Web Services** with JAX-RS and Jersey
- **Spring Boot** applications with JPA and REST controllers
- **Service-Oriented Architecture** (SOA) patterns
- **Enterprise Integration** patterns and best practices

## 📁 Project Structure

```
ss/
├── practica_1/     # XML Processing with JAXB
├── practica_2/     # SOAP Web Services Generation
├── practica_3/     # Web Services Client/Server Implementation
├── practica_4/     # RESTful Services with Jersey (Links & No-Links)
├── practica_5/     # Advanced REST API Development
└── practica_6/     # Spring Boot Application with JPA & REST
```

## 🛠️ Technologies & Frameworks

### Core Technologies
- **Java 8** - Primary programming language
- **Maven** - Build automation and dependency management
- **XML/XSD** - Data exchange and validation

### Web Services & APIs
- **JAX-WS** - SOAP Web Services development
- **JAX-RS** - RESTful Web Services
- **Jersey** - JAX-RS implementation
- **JAXB** - XML binding and marshalling

### Spring Ecosystem
- **Spring Boot 2.7.0** - Application framework
- **Spring Data JPA** - Database access and ORM
- **Spring Web** - Web layer and REST controllers
- **Spring Boot Starter** - Auto-configuration

### Database & Persistence
- **H2 Database** - In-memory database for development
- **JPA/Hibernate** - Object-relational mapping
- **Spring Data JPA** - Repository pattern implementation

### Additional Tools
- **Metro/GlassFish** - Web Services runtime
- **Maven War Plugin** - Web application packaging
- **JUnit** - Unit testing framework

## 📚 Practice Details

### Practice 1: XML Processing with JAXB
**Technologies**: JAXB API, XML Schema Validation
- XML marshalling and unmarshalling
- Schema validation and generation
- Java object binding

### Practice 2: SOAP Web Services Generation
**Technologies**: JAX-WS, Maven JAXWS Plugin
- WSDL-first web service development
- Code generation from WSDL
- Service endpoint implementation

### Practice 3: Web Services Integration
**Technologies**: JAX-WS Runtime, Metro, GlassFish
- SOAP client and server implementation
- External web service consumption
- Enterprise service integration

### Practice 4: RESTful Web Services
**Technologies**: Jersey, JAX-RS, JSON/XML
- REST API design and implementation
- HATEOAS (Hypermedia as the Engine of Application State)
- Content negotiation (JSON/XML)
- Resource linking patterns

**Sub-projects**:
- `prac4LinksServer` - REST API with HATEOAS links
- `prac4NoLinksServer` - Standard REST API
- `prac4NoLinksClient` - REST client implementation

### Practice 5: Advanced REST Development
**Technologies**: Jersey, JAX-RS, Advanced Patterns
- Complex REST service architectures
- Advanced resource management
- Service composition patterns

### Practice 6: Spring Boot Enterprise Application
**Technologies**: Spring Boot, Spring Data JPA, H2, REST
- Modern Spring Boot application development
- JPA entity modeling and relationships
- RESTful API with Spring MVC
- Database integration with Spring Data
- Dependency injection and auto-configuration

**Features**:
- Entity management (Cliente, Empresa, Vehiculo, Seguro, Parte)
- REST controllers with CRUD operations
- Service layer implementation
- JPA repository pattern

## 🚀 Getting Started

### Prerequisites
- **Java 8** or higher
- **Maven 3.x**
- **IDE** (Eclipse, IntelliJ IDEA, or VS Code)

### Building the Projects

Each practice is an independent Maven project. Navigate to any practice directory and run:

```bash
# Build the project
mvn clean compile

# Run tests
mvn test

# Package (for web applications)
mvn package

# For Spring Boot applications (Practice 6)
mvn spring-boot:run
```

### Running Practice 6 (Spring Boot)

```bash
cd practica_6/prac6
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### API Endpoints (Practice 6)
- `GET /clientes` - List all clients
- `POST /clientes` - Create new client
- `GET /clientes/{id}` - Get client by ID
- `PUT /clientes/{id}` - Update client
- `DELETE /clientes/{id}` - Delete client

## 🔧 Configuration

### Database Configuration (Practice 6)
The application uses H2 in-memory database by default. Configuration can be found in `application.properties`:

```properties
spring.datasource.url=jdbc:h2:mem:testdb
spring.h2.console.enabled=true
spring.jpa.hibernate.ddl-auto=create-drop
```

Access H2 Console: `http://localhost:8080/h2-console`

## 🏗️ Architecture Patterns

This project demonstrates several enterprise architecture patterns:

- **Layered Architecture** - Separation of concerns across presentation, service, and data layers
- **Repository Pattern** - Data access abstraction with Spring Data JPA
- **Dependency Injection** - Loose coupling through Spring's IoC container
- **REST Architectural Style** - Stateless, resource-based API design
- **Service-Oriented Architecture** - Modular, service-based system design

## 📖 Learning Objectives

- Understanding **Enterprise Java** development patterns
- **Web Services** design and implementation (SOAP & REST)
- **Spring Framework** ecosystem and best practices
- **XML processing** and data binding techniques
- **Database integration** with JPA and Spring Data
- **API design** principles and RESTful architectures
- **Service integration** and enterprise patterns

## 🤝 Contributing

This is an educational project for the Systems Integration course. Each practice builds upon previous concepts to create a comprehensive understanding of enterprise Java development.

## 📝 License

This project is developed for educational purposes as part of the Systems Integration course curriculum.

---

**Course**: Systems Integration (Sistemas de Software)  
**Academic Level**: University Degree  
**Focus**: Enterprise Java Development & Systems Integration
