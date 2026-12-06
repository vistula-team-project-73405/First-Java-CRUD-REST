<<<<<<< HEAD
<div align="center">

# Adel Customer Management API

**A Java REST API project by Adel Hussein**  
Vistula University · Student ID: **73405**

![Java](https://img.shields.io/badge/Java-17-1f6feb?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.2.0-0f766e?style=for-the-badge&logo=springboot&logoColor=white)
![REST API](https://img.shields.io/badge/REST-JSON-0f766e?style=for-the-badge)

</div>

---

## Project overview

A Spring Boot REST API for managing customer records. The application supports full CRUD operations, name filtering, JSON communication, request validation, and structured HTTP error responses.

## Technology stack

| Technology | Purpose |
|---|---|
| Java 17 | Application language |
| Spring Boot 4.2.0 | Application framework |
| Spring Web MVC | REST endpoints |
| Spring Data JPA | Database access |
| H2 Database | In-memory relational database |
| Jakarta Validation | Input validation |
| Maven | Build and dependency management |

## Run locally

1. Install JDK 17 or newer and open this project in IntelliJ IDEA.
2. Open `pom.xml` and allow IntelliJ to load the Maven project and dependencies.
3. Open `AdelCustomerCrudRestApplication.java`.
4. Click the green **Run** icon next to the `main` method.
5. The API will be available at `http://localhost:8080`.

The H2 database is in memory. Its data is reset when the application stops.

### Optional Maven commands

```bash
mvn spring-boot:run
```

```bash
mvn test
```

## API endpoints

All request and response bodies use JSON.

| Method | Endpoint | Description | Successful response |
|---|---|---|---|
| GET | `/api/customers` | Return all customers | 200 OK |
| GET | `/api/customers/{id}` | Return one customer | 200 OK |
| POST | `/api/customers` | Create a customer | 201 Created |
| PUT | `/api/customers/{id}` | Update a customer | 200 OK |
| DELETE | `/api/customers/{id}` | Delete a customer | 204 No Content |
| GET | `/api/customers?name=John` | Search first and last names | 200 OK |
| GET | `/api/info` | Return application information | 200 OK |

The partner statistics endpoint, `GET /api/customers/statistics`, is intentionally reserved for the partner's Pull Request.

### HTTP status codes

- `200 OK` — a request completed successfully.
- `201 Created` — a customer was created; the response includes a `Location` header.
- `204 No Content` — a customer was deleted successfully.
- `400 Bad Request` — the JSON body is invalid or fails validation.
- `404 Not Found` — the requested customer ID does not exist.

## Example requests

### Create a customer

```http
POST http://localhost:8080/api/customers
Content-Type: application/json

{
  "firstName": "John",
  "lastName": "Doe",
  "email": "john.doe@example.com"
}
```

### Get all customers

```http
GET http://localhost:8080/api/customers
```

### Filter customers by name

```http
GET http://localhost:8080/api/customers?name=John
```

### Get a customer by ID

```http
GET http://localhost:8080/api/customers/1
```

### Update a customer

```http
PUT http://localhost:8080/api/customers/1
Content-Type: application/json

{
  "firstName": "John",
  "lastName": "Smith",
  "email": "john.smith@example.com"
}
```

### Delete a customer

```http
DELETE http://localhost:8080/api/customers/1
```

### Application information

```http
GET http://localhost:8080/api/info
```

Example response:

```json
{
  "studentId": "73405",
  "applicationName": "Adel Customer Management API",
  "version": "1.0.0"
}
```

## Testing

Open `requests/Customers.http` in IntelliJ IDEA and run the requests one by one. Create a customer first, then use the ID returned by the POST response in the GET, PUT, and DELETE requests.

## Documentation screenshots

Save your own screenshots in the `doc/` directory. Include:

1. The application running in IntelliJ IDEA.
2. Successful GET all and GET by ID requests.
3. A successful POST request.
4. A successful PUT request.
5. A successful DELETE request.
6. Filtering by customer name.
7. A 400 validation error or 404 missing-customer response.
8. The partner statistics endpoint after their PR has been merged.

Suggested filenames: `app-running.png`, `get-customers.png`, `post-customer.png`, `put-customer.png`, `delete-customer.png`, `filter-customers.png`, `error-response.png`, and `statistics.png`.

## Team collaboration and Pull Requests

Add the actual links after both contributions have been merged:

- **Partner's statistics contribution to this repository:** `PASTE_MERGED_PR_URL_HERE`
- **Adel's contribution to the partner's repository:** `PASTE_MERGED_PR_URL_HERE`

Do not leave these placeholders in the final submission. The assignment requires both merged Pull Requests to be visible in GitHub history.

---

**Author:** Adel Hussein  
**Vistula Student ID:** 73405
=======
# First-Java-CRUD-REST
>>>>>>> 28fd64859fb8eacc7aa02bd4bd4dd934a318e76f
