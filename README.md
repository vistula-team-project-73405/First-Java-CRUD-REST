# Adel Customer Management API

A RESTful API developed using Java and Spring Boot as part of the First Java CRUD – REST API Extension assignment at Vistula University.

**Student:** Adel Hussein  
**Student ID:** 73405  
**Application:** Adel Customer Management API  
**Version:** 1.0.0

---

## Project Overview

The Adel Customer Management API is a Java-based REST application that provides customer management functionality through HTTP requests and JSON data exchange.

The application implements CRUD operations, customer filtering, input validation, and centralized exception handling.

### Features

- Create, retrieve, update, and delete customers.
- Retrieve customers by their ID.
- Filter customers by first or last name.
- Validate customer information.
- Handle errors using appropriate HTTP status codes.
- Provide application information through a dedicated endpoint.
- Store customer data using an H2 in-memory database.
- Support a partner-contributed customer statistics endpoint.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 17 | Programming language |
| Spring Boot 4.2.0 | Application framework |
| Spring Web MVC | REST API development |
| Spring Data JPA | Database operations |
| Hibernate | Object-relational mapping |
| H2 Database | In-memory database |
| Maven | Dependency management and build |
| Jakarta Validation | Input validation |
| IntelliJ IDEA | Development environment |

## Project Structure

```text
Adel_Customer_Management_API/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/adel/firstjavacrudrest/
│   │   │       ├── AdelCustomerCrudRestApplication.java
│   │   │       ├── Customer.java
│   │   │       ├── CustomerController.java
│   │   │       ├── CustomerService.java
│   │   │       ├── CustomerRepository.java
│   │   │       ├── CustomerNotFoundException.java
│   │   │       ├── ApiExceptionHandler.java
│   │   │       └── ApplicationInfoController.java
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│       └── java/
│           └── com/adel/firstjavacrudrest/
│               └── AdelCustomerCrudRestApplicationTests.java
│
├── requests/
│   └── Customers.http
│
├── partner-pr/
│   └── README.md
│
├── doc/
│
├── pom.xml
└── README.md
```

## Getting Started

### Prerequisites

Make sure you have installed:

- Java Development Kit (JDK) 17 or newer.
- Apache Maven.
- IntelliJ IDEA or another Java IDE.
- Git (optional, for cloning the repository).

### Installation

**1. Clone the repository**

```bash
git clone https://github.com/YOUR_USERNAME/First-Java-CRUD-REST-73405.git
```

**2. Navigate to the project directory**

```bash
cd First-Java-CRUD-REST-73405
```

**3. Compile the application**

```bash
mvn clean compile
```

**4. Run the application**

Using Maven:

```bash
mvn spring-boot:run
```

Alternatively, open the project in IntelliJ IDEA and run:

`AdelCustomerCrudRestApplication.java`

The application will start at:

```text
http://localhost:8080
```

## REST API Endpoints

All API endpoints exchange data in JSON format.

### Customer Management

| HTTP Method | Endpoint | Description | Status |
|---|---|---|---|
| GET | `/api/customers` | Retrieve all customers | 200 OK |
| GET | `/api/customers/{id}` | Retrieve a customer by ID | 200 OK |
| POST | `/api/customers` | Create a new customer | 201 Created |
| PUT | `/api/customers/{id}` | Update an existing customer | 200 OK |
| DELETE | `/api/customers/{id}` | Delete a customer | 204 No Content |
| GET | `/api/customers?name=John` | Filter customers by name | 200 OK |

### 1. Retrieve All Customers

**Request**

```http
GET http://localhost:8080/api/customers
```

**Example response**

```json
[
  {
    "id": 1,
    "firstName": "John",
    "lastName": "Doe",
    "email": "john.doe@example.com"
  }
]
```

### 2. Retrieve Customer by ID

**Request**

```http
GET http://localhost:8080/api/customers/1
```

### 3. Create a Customer

**Request**

```http
POST http://localhost:8080/api/customers
Content-Type: application/json
```

**Request body**

```json
{
  "firstName": "John",
  "lastName": "Doe",
  "email": "john.doe@example.com"
}
```

**Expected status:** `201 Created`

### 4. Update a Customer

**Request**

```http
PUT http://localhost:8080/api/customers/1
Content-Type: application/json
```

**Request body**

```json
{
  "firstName": "John",
  "lastName": "Smith",
  "email": "john.smith@example.com"
}
```

**Expected status:** `200 OK`

### 5. Delete a Customer

**Request**

```http
DELETE http://localhost:8080/api/customers/1
```

**Expected status:** `204 No Content`

### 6. Filter Customers by Name

**Request**

```http
GET http://localhost:8080/api/customers?name=John
```

The application searches both first and last names without case sensitivity.

**Expected status:** `200 OK`

---

## Application Information Endpoint

The application provides a dedicated endpoint containing its identification details.

**Request**

```http
GET http://localhost:8080/api/info
```

**Response**

```json
{
  "studentId": "73405",
  "applicationName": "Adel Customer Management API",
  "version": "1.0.0"
}
```

This endpoint is publicly accessible and does not require authentication.

---

## Customer Statistics Endpoint

**Endpoint**

```http
GET /api/customers/statistics
```

This endpoint is implemented as part of the team collaboration requirement.

It returns the total number of customers stored in the application and the student ID of the partner who implemented the functionality.

**Example response**

```json
{
  "totalCustomers": 3,
  "contributorStudentId": "PARTNER_STUDENT_ID"
}
```

The customer count is calculated dynamically from the database.

*Implementation and contribution details will be updated after the partner's Pull Request is merged.*

---

## HTTP Status Codes and Error Handling

The application uses appropriate HTTP status codes to indicate the result of each request.

| Status Code | Description |
|---|---|
| 200 OK | Request completed successfully |
| 201 Created | Customer successfully created |
| 204 No Content | Customer successfully deleted |
| 400 Bad Request | Invalid input or validation failure |
| 404 Not Found | Requested customer does not exist |

### Example: Customer Not Found

**Request**

```http
GET http://localhost:8080/api/customers/9999
```

**Response**

```json
{
  "status": 404,
  "error": "Not Found",
  "message": "Customer with id 9999 not found"
}
```

### Input Validation

Customer information is validated before being saved or updated.

- First name cannot be empty.
- Last name cannot be empty.
- Email cannot be empty.
- Email must have a valid format.

Invalid input results in `400 Bad Request`.

---

## Database

The application uses an H2 in-memory database together with Spring Data JPA.

Customer information is stored during application execution.

**Note:** Since an in-memory database is used, customer records are reset when the application is restarted.

## Testing

The API was tested using IntelliJ IDEA's built-in HTTP Client.

The HTTP requests are available in:

```text
requests/Customers.http
```

The tests cover:

- Retrieving all customers.
- Creating customers.
- Retrieving customers by ID.
- Updating customers.
- Deleting customers.
- Filtering customers by name.
- Testing invalid requests.
- Verifying application information.
- Verifying customer statistics.

## Screenshots and Documentation

The following screenshots demonstrate the application and its REST API functionality.

## Screenshots and Documentation

The following screenshots demonstrate the application running and the successful execution of its REST API operations.

### Application Running

![Application running](doc/app-running(1).png)


![Application running](doc/app-running(2).png)


![Application running](doc/app-running(3).png)


![Application running](doc/app-running(4).png)
### Application Information

![Application information](doc/info-endpoint.png)

### GET – Retrieve All Customers

![GET all customers](doc/get-customers.png)

### GET – Retrieve Customer by ID

![GET customer by ID](doc/get-customer-by-id.png)

### POST – Create Customer

![POST create customer](doc/create-customer.png)

### PUT – Update Customer

![PUT update customer](doc/update-customer.png)

### DELETE – Delete Customer

![DELETE customer](doc/delete-customer.png)

### Filter Customers by Name

![Filter customers](doc/filter-customers.png)

### Error Handling

**Invalid email – 400 Bad Request**

![Invalid email error](doc/invalid-email.png)

**Customer not found – 404 Not Found**

![Customer not found error](doc/not-found.png)

### Customer Statistics

*To be added after the partner's contribution is merged and tested.*

<!-- Add statistics.png here after completing the partner contribution -->


---

## Team Collaboration

This project was developed with the required pair collaboration workflow using GitHub Pull Requests.

Both contributions must be reviewed and merged.

### Partner's Contribution to My Repository

**Feature:** Customer Statistics Endpoint

**Repository:** Adel Customer Management API

**Pull Request:** [ADD PARTNER'S MERGED PR LINK HERE]

### My Contribution to Partner's Repository

**Feature:** Customer Statistics Endpoint

**Pull Request:** [ADD MY MERGED PR LINK HERE]

---

## Author

**Adel Hussein**

Student ID: 73405

Vistula University  
Computer Engineering

**Project:** First Java CRUD – REST API Extension

