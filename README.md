Backend приложения для управления проектами и задачами технической поддержки.

- Java, Spring Boot
- Spring Security, JWT
- Spring Data JPA, Hibernate
- PostgreSQL, Flyway
- Maven

Создать базу данных PostgreSQL:


CREATE DATABASE support;


Настроить переменные окружения:

DB_URL=jdbc:postgresql://localhost:5432/support
DB_USERNAME=postgres
DB_PASSWORD=your_password


Flyway автоматически создаёт структуру БД и заполняет её начальными данными при первом запуске.

Backend: `http://localhost:8080`

API: `http://localhost:8080/api`

### Тестовые учётные записи

| Роль | Username | Password |
|---|---|---|
| ADMIN | admin | 123123 |
| SPECIALIST | ivan.petrov | 123123 |
| SPECIALIST | anna.smirnova | 123123 |
| SPECIALIST | alex.sidorov | 123123 |

