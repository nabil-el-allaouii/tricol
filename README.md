# Tricol Supplier Management - Spring Dependencies Guide

## Spring Framework Dependencies

### Core Spring Dependencies

#### 1. **spring-core** (6.1.14)
- **Purpose**: Foundation of Spring Framework
- **Contains**: IoC container, resource loading, utilities
- **Key Classes**: `ApplicationContext`, `BeanFactory`

#### 2. **spring-beans** (6.1.14)
- **Purpose**: Bean definition and dependency injection
- **Contains**: Bean creation, wiring, lifecycle management
- **Key Annotations**: `@Bean`, `@Autowired`, `@Component`

#### 3. **spring-context** (6.1.14)
- **Purpose**: Configuration and context management
- **Contains**: Configuration annotations, component scanning
- **Key Annotations**: `@Configuration`, `@ComponentScan`, `@EnableWebMvc`

### Web Layer Dependencies

#### 4. **spring-webmvc** (6.1.14)
- **Purpose**: Web MVC framework
- **Contains**: Controllers, REST support, view resolution
- **Key Annotations**: `@RestController`, `@RequestMapping`, `@GetMapping`

#### 5. **jakarta.servlet-api** (6.0.0)
- **Purpose**: Servlet specification for web containers
- **Scope**: `provided` (supplied by Tomcat)
- **Contains**: `ServletContext`, `HttpServletRequest`

### Data Layer Dependencies

#### 6. **spring-orm** (6.1.14)
- **Purpose**: Object-Relational Mapping integration
- **Contains**: JPA integration, transaction support
- **Key Classes**: `LocalContainerEntityManagerFactoryBean`

#### 7. **spring-tx** (6.1.14)
- **Purpose**: Transaction management
- **Contains**: Declarative transactions
- **Key Annotations**: `@Transactional`, `@EnableTransactionManagement`

#### 8. **spring-data-jpa** (3.1.5)
- **Purpose**: JPA repository abstraction
- **Contains**: Repository interfaces, query methods
- **Key Annotations**: `@EnableJpaRepositories`

### Persistence Dependencies

#### 9. **hibernate-core** (6.2.24.Final)
- **Purpose**: JPA implementation
- **Contains**: Entity management, query execution
- **Key Features**: ORM mapping, HQL, criteria queries

#### 10. **jakarta.persistence-api** (3.1.0)
- **Purpose**: JPA specification
- **Contains**: Entity annotations, persistence context
- **Key Annotations**: `@Entity`, `@Id`, `@Table`

#### 11. **mysql-connector-j** (8.1.0)
- **Purpose**: MySQL database driver
- **Contains**: JDBC driver for MySQL connectivity

### Utility Dependencies

#### 12. **jackson-databind** (2.15.2)
- **Purpose**: JSON serialization/deserialization
- **Contains**: Object-to-JSON mapping for REST APIs

#### 13. **slf4j-api** + **logback-classic**
- **Purpose**: Logging framework
- **Contains**: Logging abstraction and implementation

#### 14. **jakarta.validation-api** (3.0.2)
- **Purpose**: Bean validation
- **Contains**: Validation annotations
- **Key Annotations**: `@NotNull`, `@Valid`

## Dependency Relationships

```
spring-context
├── spring-beans
├── spring-core
└── spring-webmvc
    └── jakarta.servlet-api

spring-data-jpa
├── spring-orm
├── spring-tx
├── jakarta.persistence-api
└── hibernate-core
    └── mysql-connector-j
```

## Configuration Flow

1. **spring-context** provides `@Configuration` and `@EnableWebMvc`
2. **spring-beans** handles dependency injection with `@Autowired`
3. **spring-webmvc** enables REST controllers with `@RestController`
4. **spring-data-jpa** creates repositories with `@EnableJpaRepositories`
5. **hibernate-core** implements JPA with **mysql-connector-j**

## Common Issues

- **Missing spring-context**: `@EnableWebMvc` not found
- **Missing servlet-api**: `ServletContext` not found
- **Missing spring-orm**: JPA configuration fails
- **Missing mysql-connector**: Database connection fails