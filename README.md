# NTU DP Finder

A lightweight web application for searching and saving Moodle courses from the National Technical University "Dnipro Polytechnic" ([do.nmu.org.ua](https://do.nmu.org.ua)).

## What it does

Students often struggle to find the right Moodle course page — especially when there are multiple sections for the same subject. This tool lets you search courses by name, teacher, or department, and save your personal list for quick access.

- **Search** — queries the NMU Moodle site in real time and caches results locally for 60 minutes
- **Save** — add courses to your personal list (stored per browser session)
- **History** — recent searches are shown on the home page as quick-access chips
- **Direct links** — every result links straight to the course page on do.nmu.org.ua

## Tech stack

| Layer | Technology |
|---|---|
| Backend | Java 17, Spring Boot 3.x |
| Web layer | Spring Web (MVC + REST) |
| Templating | Thymeleaf |
| Database | H2 (file mode, persisted to `./data/ntudpdb.mv.db`) |
| ORM | Spring Data JPA / Hibernate |
| Parser | Jsoup |
| Utilities | Lombok |

## Requirements

- Java 17+
- Maven 3.8+ (or use the included `mvnw` wrapper)
- Internet access to reach `do.nmu.org.ua`

## Running locally

```bash
./mvnw spring-boot:run
```

Open [http://localhost:8080](http://localhost:8080) in your browser.

The H2 console is available at [http://localhost:8080/h2-console](http://localhost:8080/h2-console)  
JDBC URL: `jdbc:h2:file:./data/ntudpdb` · User: `sa` · Password: *(empty)*

## Project structure

```
src/main/java/org/example/ntudpfinder/
├── config/         # Jsoup timeout & cache TTL settings
├── controller/     # CourseController (Thymeleaf) + UserCourseController (REST)
├── dto/            # Data transfer objects
├── mapper/         # Entity & DTO converters
├── model/          # JPA entities: SearchLog, CachedResult, UserCourse
├── repository/     # Spring Data repositories
└── service/        # CourseService, UserCourseService, ParserService
```