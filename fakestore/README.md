# FakeStore Product API

A Spring Boot backend that reads products from the public [FakeStore API](https://fakestoreapi.com) and manages its own products in MySQL, with validation, global exception handling and pagination.

## Built with

Java 21, Spring Boot (Web MVC, Data JPA, Validation), MySQL, Maven

## Run it

1. Install Java 21 or newer and MySQL, and start MySQL.
2. In the project folder, run:

```bash
export DB_PASSWORD='your-mysql-password'
./mvnw spring-boot:run
```

3. Open http://localhost:8080/products

The `fakestore_db` database and the `products` table are created automatically.

## Endpoints

### FakeStore API

| Method | URL | What it does | Success |
|---|---|---|---|
| GET | `/fakestore/products` | Lists products from FakeStore | 200 |
| GET | `/fakestore/products/{id}` | Gets one FakeStore product | 200 |
| POST | `/fakestore/import` | Saves FakeStore products to MySQL, skipping titles already saved | 200 |

### Products (MySQL)

| Method | URL | What it does | Success |
|---|---|---|---|
| POST | `/products` | Creates a product | 201 |
| GET | `/products` | Lists all products | 200 |
| GET | `/products/{id}` | Gets one product | 200 |
| GET | `/products/page?page=0&size=5&sortBy=price&direction=desc` | Gets one page of products | 200 |
| PUT | `/products/{id}` | Updates a product | 200 |
| DELETE | `/products/{id}` | Deletes a product | 204 |

Body for POST and PUT:

```json
{
  "title": "Notebook",
  "price": 49.50,
  "description": "200 page ruled notebook",
  "category": "stationery",
  "image": "https://example.com/notebook.jpg"
}
```

`title`, `price` and `category` are required, and `price` must be greater than 0.

## Errors

`GlobalExceptionHandler` returns these errors in one format:

```json
{
  "timestamp": "2026-12-29T16:00:00",
  "status": 404,
  "error": "Not Found",
  "message": "Product not found with id 99999",
  "path": "/products/99999",
  "fieldErrors": {}
}
```

| Status | When |
|---|---|
| 400 | Validation fails, the JSON is invalid, or the id or page values are wrong |
| 404 | The product doesn't exist |
| 502 | FakeStore API can't be reached or returns an error |

## Test with Postman

Import `postman/FakeStore.postman_collection.json`, start the app and run the collection from top to bottom. Each request checks its own status code.

## Project structure

- `controller`: receives web requests
- `service`: the main logic, including calls to FakeStore API
- `repository`: reads and writes to MySQL
- `model`: the database table
- `dto`: the shape of request and response data
- `exception`: the custom exception, error format and global handler
