# Books API — Spring Web Demo
## ארכיטקטורת שרת/לקוח | Client/Server Architecture

קוד הדוגמה לשיעור ארכיטקטורת תוכנה.

---

## מבנה הפרויקט

```
spring-code/
├── server/          ← Spring Boot REST API Server (port 8080)
│   └── src/main/java/com/example/bookapi/
│       ├── BookApiApplication.java     ← @SpringBootApplication
│       ├── DataSeeder.java             ← טוען 6 ספרים לדוגמה
│       ├── controller/
│       │   └── BookController.java     ← @RestController — ממשק HTTP
│       ├── service/
│       │   └── BookService.java        ← לוגיקה עסקית
│       ├── repository/
│       │   └── BookRepository.java     ← JpaRepository — גישה ל-DB
│       ├── model/
│       │   └── Book.java               ← @Entity — טבלת books
│       ├── dto/
│       │   └── BookDto.java            ← Data Transfer Object
│       └── exception/
│           └── BookNotFoundException.java
│
└── client/          ← Spring Boot REST API Client (port 8081)
    └── src/main/java/com/example/bookclient/
        ├── BookClientApplication.java
        ├── config/
        │   └── RestClientConfig.java   ← הגדרת RestClient bean
        ├── client/
        │   └── BookClient.java         ← כל קריאות ה-HTTP
        ├── model/
        │   └── Book.java               ← מודל צד לקוח
        └── runner/
            └── DemoRunner.java         ← מריץ demo אוטומטי
```

---

## הרצה

### דרישות מקדימות
- Java 21+
- Maven 3.9+ (או השתמשו ב-`./mvnw` הכלול)

### שלב 1 — הפעלת השרת

```bash
cd server
./mvnw spring-boot:run
```

השרת עולה על http://localhost:8080

בדיקה מהירה:
```bash
curl http://localhost:8080/api/v1/books
```

Swagger UI: http://localhost:8080/swagger-ui.html
H2 Console: http://localhost:8080/h2-console (JDBC URL: `jdbc:h2:mem:bookdb`)

### שלב 2 — הפעלת הלקוח (בטרמינל נפרד)

```bash
cd client
./mvnw spring-boot:run
```

הלקוח יריץ אוטומטית את כל הפעולות: GET, POST, PUT, DELETE.
תוצאות יודפסו לקונסול.

---

## נקודות API

| Method | URL                        | תיאור                        |
|--------|----------------------------|------------------------------|
| GET    | /api/v1/books              | רשימת כל הספרים              |
| GET    | /api/v1/books/{id}         | ספר לפי ID                   |
| GET    | /api/v1/books?author=X     | סינון לפי מחבר               |
| GET    | /api/v1/books?genre=X      | סינון לפי ז'אנר              |
| GET    | /api/v1/books?search=X     | חיפוש לפי כותרת              |
| POST   | /api/v1/books              | יצירת ספר חדש (201 Created)  |
| PUT    | /api/v1/books/{id}         | עדכון ספר קיים               |
| DELETE | /api/v1/books/{id}         | מחיקת ספר (204 No Content)   |

### דוגמת POST עם curl

```bash
curl -X POST http://localhost:8080/api/v1/books \
  -H "Content-Type: application/json" \
  -d '{"title":"Refactoring","author":"Martin Fowler","year":2018,"genre":"Software Engineering"}'
```

---

## נקודות מפתח לשיעור

1. **@RestController** = @Controller + @ResponseBody → מחזיר JSON אוטומטית
2. **POST מחזיר 201** + Location header → `ResponseEntity.created(uri).body(dto)`
3. **DELETE מחזיר 204** → `ResponseEntity.noContent().build()`
4. **DTO, לא Entity** → `BookDto.from(book)` בכל החזרה מ-Controller
5. **RestClient** (Spring 6.1) → fluent API ל-HTTP calls מצד הלקוח
6. **ParameterizedTypeReference** → נדרש עבור `List<Book>` (Java type erasure)
