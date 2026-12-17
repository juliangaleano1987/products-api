## Layer audit

A — Pass. No controller directly references a repository.

B — Pass. ProductService does not use HTTP classes.

C — Pass. ProductController delegates business logic to ProductService.

D — Pass. ProductService throws ProductNotFoundException, and GlobalExceptionHandler returns the HTTP 404 response.

E — Pass. ProductService depends on the ProductRepository interface rather than its implementation.

F — Pass. Dependencies are provided through constructor injection instead of field injection.

G — Pass. Controllers and services do not store per-request data in their fields.

## Architecture rationale

### 1. Name the architecture
The product API uses a three-layer architecture. ProductController handles HTTP requests and calls ProductService, which manages the application logic. InMemoryProductRepository is responsible for storing and retrieving products through the ProductRepository interface. GlobalExceptionHandler handles exceptions and returns the appropriate HTTP response, keeping error handling separate from the service layer.
### 2. Justify it with a quality
The application has low coupling because ProductService depends on the ProductRepository interface rather than a concrete implementation. Constructor injection allows dependencies to be provided without creating them inside the service. The architecture also supports high cohesion because each layer has a specific responsibility. This follows the Repository and Dependency Injection patterns.
### 3. Show the evidence
The class diagram shows the relationships between the different layers. The sequence diagram for POST /products shows how a product is created and returned with a 201 Created response. ProductServiceTest provides evidence of service behaviour, while ARCHITECTURE-NOTES.md documents the seven architecture checks completed during Tutorial 9.
### 4. State the trade-off
The application uses in-memory storage to keep the implementation simple and focus on object-oriented design. However, newly added products are lost when the application restarts, and the storage cannot be shared between application instances. Moving to a database would require a new repository implementation and additional configuration, but the service could remain unchanged.

## Coursework self-audit

| LO | Evidence | Status |
|---|---|---|
| LO1 | Product, DigitalProduct, PhysicalProduct and Discountable | Done |
| LO2 | ProductController and GlobalExceptionHandler | Missing |
| LO3 | Layer audit, ProductRepository and unit tests | Missing |
| LO4 | Architecture rationale and TESTING-NOTES.md | Missing |
| LO5 | UML diagrams, Swagger screenshots and Git commits | Missing |

## Still to do

1. Complete REST API status codes and review
   exception handling — 19 December 2026.

2. Review Mockito tests and add a WebMvcTest
   — 20 December 2026.

3. Complete the sustainability, ethics and
   AI-use sections of the report — 22 December 2026.

### Question for my tutor

Is @ControllerAdvice acceptable for the coursework
when ResponseEntity is used, or should I use
@RestControllerAdvice?