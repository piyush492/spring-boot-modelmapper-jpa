# Spring Boot + JPA + ModelMapper Full-Stack Demo

A full-stack Spring Boot application demonstrating core Spring dependency injection annotations (`@Configuration`, `@Bean`, `@Component`, `@Qualifier`, `@Autowired`), third-party library management using **ModelMapper**, **MySQL + Spring Data JPA** persistence, and a built-in **HTML/CSS/JS** frontend.

---

## Key Concepts & Annotations Demonstrated

- **`@Configuration` & `@Bean` (`AppConfig.java`):** Registers and manages the third-party `ModelMapper` library inside the Spring IoC container.
- **`@Component` (`SafeDtoFormatter`, `MaskedFormatter`, `UserService`):** Automatically scans and registers application-owned beans.
- **`@Qualifier` (`UserService.java`):** Resolves bean ambiguity between multiple `DataFormatter` implementations (`standardDtoBean` vs. `uppercaseDtoBean`).
- **DTO Pattern (`UserEntity` -> `UserDTO`):** Uses `ModelMapper` to convert database entities into safe JSON responses while hiding sensitive fields (`secretPassword`).
- **Spring Data JPA (`UserRepository.java`):** Handles MySQL CRUD operations (`save`, `findAll`, `deleteById`) with zero boilerplate SQL.
- **Built-in Frontend (`static/index.html`):** Interactive web UI using JavaScript `fetch()` to add, view, and delete users in real time.

---

## Tech Stack

- **Backend:** Java, Spring Boot, Spring Web, Spring Data JPA
- **Third-Party Library:** ModelMapper (`3.2.1`)
- **Database:** MySQL
- **Frontend:** HTML5, CSS3, Vanilla JavaScript (`Fetch API`)
- **Build Tool:** Maven

---

## Project Structure

```text
src/main/
 ├── java/com/example/mapperdemo/
 │    ├── MapperdemoApplication.java      # Main Spring Boot entry point
 │    ├── config/
 │    │    └── AppConfig.java              # @Configuration & @Bean setup for ModelMapper
 │    ├── model/
 │    │    ├── UserEntity.java             # JPA Entity mapped to MySQL 'users' table
 │    │    └── UserDTO.java                # Safe DTO response (password excluded)
 │    ├── repository/
 │    │    └── UserRepository.java         # Spring Data JPA repository
 │    ├── service/
 │    │    ├── DataFormatter.java          # Formatting contract interface
 │    │    ├── SafeDtoFormatter.java       # @Component("standardDtoBean")
 │    │    ├── MaskedFormatter.java        # @Component("uppercaseDtoBean")
 │    │    └── UserService.java            # Business logic with @Qualifier
 │    └── controller/
 │         └── UserController.java         # REST API endpoints (/api/users)
 └── resources/
      ├── application.properties           # Database & JPA configuration
      └── static/
           └── index.html                  # Frontend UI
