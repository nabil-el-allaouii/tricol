# SupplierController - Complete Documentation

## Overview
The `SupplierController` is a REST API controller that manages supplier operations in the Tricol application. It provides full CRUD (Create, Read, Update, Delete) functionality for supplier entities through HTTP endpoints.

## Class Structure

### Package Declaration
```java
package org.tricol.controller;
```
- Organizes the controller within the application's controller layer
- Follows standard Maven directory structure

### Imports Analysis
```java
import jakarta.validation.Valid;                    // Bean validation
import org.springframework.http.HttpStatus;         // HTTP status codes
import org.springframework.http.ResponseEntity;     // HTTP response wrapper
import org.springframework.web.bind.annotation.*;   // Spring MVC annotations
import org.tricol.model.Supplier;                  // Domain model
import org.tricol.service.SupplierService;         // Business logic layer
import java.util.List;                             // Collections
import java.util.Optional;                         // Null-safe wrapper
```

## Class-Level Annotations

### @RestController
```java
@RestController
```
**Purpose**: Combines `@Controller` and `@ResponseBody`
- **Functionality**: 
  - Marks class as a Spring MVC controller
  - Automatically serializes return values to JSON/XML
  - Eliminates need for `@ResponseBody` on each method
- **HTTP Response**: All methods return data directly in response body

### @RequestMapping
```java
@RequestMapping("/api/v1/suppliers")
```
**Purpose**: Defines base URL path for all endpoints
- **Base Path**: `/api/v1/suppliers`
- **Versioning**: `v1` allows API versioning
- **RESTful**: Follows REST naming conventions
- **Applied to**: All methods inherit this base path

## Constructor Injection

### Dependency Injection
```java
private final SupplierService supplierService;

public SupplierController(SupplierService supplierService){
    this.supplierService = supplierService;
}
```
**Benefits**:
- **Immutable**: `final` keyword ensures dependency can't be changed
- **Constructor Injection**: Preferred over field injection
- **Testability**: Easy to mock dependencies in unit tests
- **Spring Auto-wiring**: Spring automatically injects the service

## API Endpoints Analysis

### 1. GET All Suppliers
```java
@GetMapping
public List<Supplier> getAllSuppliers(@RequestParam(value = "sort", required = false) String sort)
```

**HTTP Method**: `GET /api/v1/suppliers`

**Functionality**:
- Retrieves all suppliers from database
- Optional sorting by company name
- Returns JSON array of supplier objects

**Parameters**:
- `sort`: Optional query parameter
- `value = "sort"`: Explicit parameter name
- `required = false`: Parameter is optional

**Logic Flow**:
```java
if ("name".equals(sort)) {
    return supplierService.findAllSortedByName();  // Sorted by company name
}
return supplierService.findAll();                 // Default order
```

**Example Requests**:
- `GET /api/v1/suppliers` → All suppliers
- `GET /api/v1/suppliers?sort=name` → Sorted by name

### 2. GET Supplier by ID
```java
@GetMapping("/{id}")
public ResponseEntity<Supplier> getSupplierById(@PathVariable Long id)
```

**HTTP Method**: `GET /api/v1/suppliers/{id}`

**Functionality**:
- Retrieves single supplier by ID
- Returns 404 if supplier not found
- Uses ResponseEntity for proper HTTP status codes

**Parameters**:
- `@PathVariable Long id`: Extracts ID from URL path

**Logic Flow**:
```java
Optional<Supplier> supplier = supplierService.findById(id);
return supplier.map(ResponseEntity::ok)                    // 200 OK if found
        .orElse(ResponseEntity.notFound().build());        // 404 if not found
```

**Response Codes**:
- `200 OK`: Supplier found and returned
- `404 NOT FOUND`: Supplier with given ID doesn't exist

### 3. POST Create Supplier
```java
@PostMapping
public ResponseEntity<Supplier> createSupplier(@Valid @RequestBody Supplier supplier)
```

**HTTP Method**: `POST /api/v1/suppliers`

**Functionality**:
- Creates new supplier in database
- Validates input data
- Returns created supplier with generated ID

**Parameters**:
- `@Valid`: Triggers bean validation
- `@RequestBody`: Deserializes JSON to Supplier object

**Logic Flow**:
```java
try {
    Supplier saved = supplierService.save(supplier);
    return ResponseEntity.status(HttpStatus.CREATED).body(saved);  // 201 CREATED
} catch (IllegalArgumentException e) {
    return ResponseEntity.badRequest().build();                   // 400 BAD REQUEST
}
```

**Response Codes**:
- `201 CREATED`: Supplier successfully created
- `400 BAD REQUEST`: Validation failed or invalid data

### 4. PUT Update Supplier
```java
@PutMapping("/{id}")
public ResponseEntity<Supplier> updateSupplier(@PathVariable Long id, @Valid @RequestBody Supplier supplier)
```

**HTTP Method**: `PUT /api/v1/suppliers/{id}`

**Functionality**:
- Updates existing supplier
- Validates input data
- Returns updated supplier

**Parameters**:
- `@PathVariable Long id`: Supplier ID to update
- `@Valid @RequestBody Supplier supplier`: Updated supplier data

**Logic Flow**:
```java
try {
    Supplier updated = supplierService.update(id, supplier);
    return ResponseEntity.ok(updated);                    // 200 OK
} catch (IllegalArgumentException e) {
    return ResponseEntity.notFound().build();            // 404 NOT FOUND
}
```

**Response Codes**:
- `200 OK`: Supplier successfully updated
- `404 NOT FOUND`: Supplier with given ID doesn't exist

### 5. DELETE Supplier
```java
@DeleteMapping("/{id}")
public ResponseEntity<Void> deleteSupplier(@PathVariable Long id)
```

**HTTP Method**: `DELETE /api/v1/suppliers/{id}`

**Functionality**:
- Deletes supplier by ID
- Returns no content on success

**Parameters**:
- `@PathVariable Long id`: Supplier ID to delete

**Logic Flow**:
```java
supplierService.delete(id);
return ResponseEntity.noContent().build();              // 204 NO CONTENT
```

**Response Codes**:
- `204 NO CONTENT`: Supplier successfully deleted

## Complete Annotations Reference

### Spring MVC Annotations

#### @RestController
- **Purpose**: Marks class as REST controller
- **Combines**: `@Controller` + `@ResponseBody`
- **Effect**: All methods return data in response body
- **Content-Type**: Automatically sets to `application/json`

#### @RequestMapping
- **Purpose**: Maps HTTP requests to handler methods
- **Level**: Class or method level
- **Attributes**:
  - `value/path`: URL path
  - `method`: HTTP method (GET, POST, etc.)
  - `produces`: Response content type
  - `consumes`: Request content type

#### @GetMapping
- **Purpose**: Shortcut for `@RequestMapping(method = RequestMethod.GET)`
- **Usage**: Read operations
- **Idempotent**: Safe to call multiple times
- **Cacheable**: Responses can be cached

#### @PostMapping
- **Purpose**: Shortcut for `@RequestMapping(method = RequestMethod.POST)`
- **Usage**: Create operations
- **Non-idempotent**: Multiple calls create multiple resources
- **Request Body**: Usually contains data to create

#### @PutMapping
- **Purpose**: Shortcut for `@RequestMapping(method = RequestMethod.PUT)`
- **Usage**: Update operations (full replacement)
- **Idempotent**: Multiple calls have same effect
- **Request Body**: Contains complete updated resource

#### @DeleteMapping
- **Purpose**: Shortcut for `@RequestMapping(method = RequestMethod.DELETE)`
- **Usage**: Delete operations
- **Idempotent**: Multiple calls have same effect
- **No Body**: Usually no request body needed

### Parameter Binding Annotations

#### @RequestParam
- **Purpose**: Binds query parameters to method parameters
- **Attributes**:
  - `value/name`: Parameter name in request
  - `required`: Whether parameter is mandatory (default: true)
  - `defaultValue`: Default value if parameter missing
- **Example**: `?sort=name&page=1`

#### @PathVariable
- **Purpose**: Binds URL path segments to method parameters
- **Usage**: Extract dynamic parts of URL
- **Example**: `/suppliers/{id}` → `@PathVariable Long id`
- **Type Conversion**: Automatic conversion to parameter type

#### @RequestBody
- **Purpose**: Binds HTTP request body to method parameter
- **Deserialization**: JSON → Java object
- **Content-Type**: Usually `application/json`
- **Validation**: Works with `@Valid` annotation

### Validation Annotations

#### @Valid
- **Purpose**: Triggers bean validation on parameter
- **JSR-303**: Java Bean Validation specification
- **Validation**: Checks `@NotNull`, `@Size`, `@Email`, etc.
- **Error Handling**: Throws `MethodArgumentNotValidException` on failure

### HTTP Response Handling

#### ResponseEntity<T>
- **Purpose**: Represents complete HTTP response
- **Components**:
  - **Body**: Response data (T)
  - **Status**: HTTP status code
  - **Headers**: HTTP headers
- **Builder Pattern**: Fluent API for construction

#### HttpStatus Enum
- **200 OK**: Request successful
- **201 CREATED**: Resource created successfully
- **204 NO CONTENT**: Request successful, no response body
- **400 BAD REQUEST**: Invalid request data
- **404 NOT FOUND**: Resource not found
- **500 INTERNAL SERVER ERROR**: Server error

## Best Practices Implemented

### 1. RESTful Design
- **Resource-based URLs**: `/suppliers` not `/getSuppliers`
- **HTTP Methods**: Proper use of GET, POST, PUT, DELETE
- **Status Codes**: Appropriate HTTP status codes
- **JSON Format**: Consistent data format

### 2. Error Handling
- **Try-Catch**: Proper exception handling
- **HTTP Status**: Meaningful status codes
- **ResponseEntity**: Structured error responses

### 3. Validation
- **Bean Validation**: `@Valid` annotation
- **Input Validation**: Server-side validation
- **Error Responses**: 400 Bad Request for invalid data

### 4. Dependency Injection
- **Constructor Injection**: Preferred injection method
- **Final Fields**: Immutable dependencies
- **Service Layer**: Separation of concerns

### 5. Optional Handling
- **Optional<T>**: Null-safe operations
- **Method Chaining**: Fluent API usage
- **Default Values**: Graceful handling of missing data

## API Usage Examples

### Create Supplier
```http
POST /api/v1/suppliers
Content-Type: application/json

{
  "companyName": "Tech Solutions Inc",
  "email": "contact@techsolutions.com",
  "ice": "123456789012345",
  "phone": "+1234567890",
  "address": "123 Tech Street",
  "city": "Tech City",
  "contactPerson": "John Doe"
}
```

### Get All Suppliers (Sorted)
```http
GET /api/v1/suppliers?sort=name
```

### Update Supplier
```http
PUT /api/v1/suppliers/1
Content-Type: application/json

{
  "companyName": "Updated Tech Solutions",
  "email": "new@techsolutions.com",
  "ice": "123456789012345",
  "phone": "+1234567890",
  "address": "456 New Street",
  "city": "New City",
  "contactPerson": "Jane Smith"
}
```

### Delete Supplier
```http
DELETE /api/v1/suppliers/1
```

This controller follows Spring Boot best practices and provides a complete REST API for supplier management with proper error handling, validation, and HTTP status codes.