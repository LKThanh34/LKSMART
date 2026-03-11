# AI Assistant Instructions for lksmart-commerce-api

This Spring Boot service is a fairly standard layered Java web application.  The
number one goal for AI agents is to follow the existing structure and not invent
new architectural styles.

## 1. Project overview

- **Single Spring Boot application** (`LksmartCommerceApiApplication`).
- Built with **Java 17** and managed by **Maven** (wrapper scripts `mvnw`/`mvnw.cmd`).
- Dependencies include `spring-boot-starter-web`, `data-jpa`, `security`,
  `validation` and `mysql-connector-j`.  Lombok is used for boilerplate.
- There is no microservice mesh; everything lives under package
  `com.lksmart.api`.
- `application.yml` is currently empty but is where you configure database
  URLs, security settings, etc.  Use YAML keys matching Spring Boot property
  names (e.g. `spring.datasource.*`, `spring.security.*`).

## 2. Package conventions

The source tree is organised by role rather than feature:

```
src/main/java/com/lksmart/api/
    config/      # Spring configuration classes (security, beans, etc.)
    controller/  # REST controllers annotated with @RestController
    service/     # Business logic, typically @Service beans
    repository/  # Spring Data JPA repositories
    dto/         # Data transfer objects used for request/response bodies
```

- Controllers receive HTTP requests, perform minimal validation (`@Valid`) and
  delegate to services.
- Services contain transactional business operations.  Annotate methods with
  `@Transactional` when they modify more than one repository or require a
  rollback boundary.
- Repositories extend `JpaRepository<Entity,ID>`.  Entities themselves are
  placed alongside the repository or in `dto`/`model` if they are simple.
- DTOs carry JSON payloads; they may use Lombok (`@Data`, `@Builder`) and
  javax‑validation annotations (`@NotNull`, `@Size`, etc.).

Follow the same folder naming for any new components.  Do not introduce
feature‑based packages unless the change is large enough to justify it and
you’ve discussed it with a maintainer.

## 3. Build & run workflows

- **Compile & package**: `./mvnw clean package` (Windows: `mvnw.cmd`).
- **Run from IDE**: launch `LksmartCommerceApiApplication` main method; the
  application uses the default embedded Tomcat.
- **Run via Maven**: `./mvnw spring-boot:run`.
- **Tests**: `./mvnw test` or `./mvnw verify`.  The only existing test is a
  simple `@SpringBootTest` that ensures the context starts.
- **Docker/OCI image**: the Spring Boot Maven plugin supports
  `./mvnw spring-boot:build-image` if you want to containerise.

Careful: the parent POM adds a few inherited fields (license, developers) that
are deliberately overridden in `pom.xml` to be empty; keep those overrides if
you edit the POM.

## 4. Coding guidelines & conventions

- Use Lombok for getters/setters/constructors to keep classes concise.
- Prefer immutable DTOs (`@Value` or `@Builder`) where possible.
- All new public methods should have basic Javadoc describing parameters and
  return values.  This assists automated tooling later.
- Use `@Slf4j` (Lombok) for logging; log at the appropriate level.
- Do not catch and swallow generic `Exception` unless you rethrow a
  meaningful custom exception.
- Exception handling for controllers is done via `@ControllerAdvice` classes in
  `config` or `controller`; add a handler when introducing new error
  conditions.

## 5. Integration points

- The only external integration in the current codebase is a MySQL database
  via Spring Data JPA.  Connection properties live in `application.yml`.
- Security is provided by Spring Security; look for configuration in `config`
  when it exists (e.g. `SecurityConfig`).  Default auto‑configuration may be
  sufficient for simple username/password authentication.

If you add other integrations (REST clients, message queues, etc.), put the
client beans in `config` and wrap them in a service class.  Unit‑test them in
isolation using mocks (Mockito / `@MockBean`).

## 6. Test patterns

- Most classes should have a unit test in `src/test/java` mirroring the
  package structure.
- Use `@SpringBootTest` sparingly; prefer slice tests (`@WebMvcTest` for
  controllers, `@DataJpaTest` for repositories) to keep the context small.
- Tests should run with `mvn test` and not require an external database; use
  the in‑memory H2 profile or Mockito for repository behaviour.

## 7. Documentation & support files

- `HELP.md` contains generic Spring Boot references and should be updated only
  if project‑specific information is added.
- There is no existing CONTRIBUTING or CODE_OF_CONDUCT file.  Keep pull
  request descriptions focused and reference `pom.xml` constraints when
  changing dependencies.

## 8. Typical issues for AI to watch

- Avoid generating `WebSecurityConfigurerAdapter` subclasses: Spring Boot 3
  uses component‑based security configuration.
- When modifying the parent POM, remember to keep the empty `<license>` and
  `<developers>` overrides if you don’t intend to inherit them.
- The source directories under `config`, `controller`, etc. may be empty;
  don't delete them — they indicate where new code belongs.

---

If anything in these instructions is unclear or if there are patterns you think
should be captured, please let me know so I can refine this guidance.