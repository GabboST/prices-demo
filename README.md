# prices-demo

# Pricing Service - Arquitectura Hexagonal

## 📋 Descripción

Servicio REST de consulta de precios implementado con Spring Boot y Arquitectura Hexagonal (Puertos y Adaptadores) para prueba tecnica.

## 🏗️ Arquitectura

### Estructura del Proyecto

```
src/main/java/com/inditex/pricing/
├── domain/                          # Capa de Dominio
│   ├── model/
│   │   ├── Price.java              # Entidad de dominio
│   │   ├── vo/                     # Value Objects que representan conceptos del dominio
│   │       ├── BrandId.java         # Value Object
│   │       ├── ProductId.java       # Value Object
│   │       └── Money.java          # Value Object
│   │
│   └── port/
│   │    └── out/
│   │        └── PriceRepositoryPort.java # Puerto de salida
│   └── service/
│       └── PriceService.java       # logica de negocio de price pura
│
├── application/                     # Capa de Aplicación
│   │
│   └── port/
│   │    ├── in/
│   │         └── PriceUseCase.java    # caso de uso de price puerto de entrada
│   └── service/
│   │    └── PriceUseCaseImpl.java       # Implementación del caso de uso
│   │
│   └── command/
│        └── GetPriceCommand.java    # Comando para la consulta de precios
│
│
└── infrastructure/                  # Capa de Infraestructura
│    └── adapter/
│        ├── in/
│        │   └── rest/
│        │       ├── PriceController.java           #controlador de price
│        │       ├── dto/                       
│        │       │   ├── PriceRequest.java
│        │       │   └── PriceResponse.java
│        │       └── mapper/        
│        │           └── PriceRestMapper.java
│        └── out/
│            └── persistence/
│                ├── PriceRepositoryAdapter.java                # Implementación del puerto de salida del domain
│                ├── entity/
│                │   └── PriceEntity.java                       #entidad JPA de Price
│                ├── repository/
│                │   └── PriceJpaRepository.java                # interfaz Repositorio JPA
│                └── mapper/
│                    └── PriceMapper.java                       # Mapper entre entidad JPA y entidad de dominio
│
│____PricesDemoApplication.java          # Clase principal de Spring Boot
                   
```

### Capas de la Arquitectura

**DOMAIN** (Núcleo del negocio)

**APPLICATION** (Casos de uso)

**INFRASTRUCTURE** (Detalles técnicos)
- Adaptadores de entrada (REST)
- Adaptadores de salida (JPA/H2)
- Configuración de frameworks
- DTOs y mappers

## 🚀 Ejecución

### Requisitos
- Java 17+
- Maven 3.6+

### Compilar y ejecutar

```bash
mvn clean install
mvn spring-boot:run
```

### Base de datos H2
- URL: http://localhost:8080/h2-console
- JDBC URL: jdbc:h2:mem:pricesdb
- Usuario: sa
- Password: (vacío)

## 🔍 API Endpoint

### GET /api/v1/prices/applicable

Consulta el precio aplicable según fecha, producto y marca.

**Parámetros:**
- `applicationDate`: Fecha de aplicación (formato: yyyy-MM-ddTHH:mm:ss)
- `productId`: ID del producto
- `brandId`: ID de la marca

**Ejemplo:**
```bash
curl "http://localhost:8080/api/v1/prices/applicable?applicationDate=2020-06-14T10:00:00&productId=35455&brandId=1"
```

**Respuesta exitosa (200):**
```json
{
  "id" : 1,
  "productId": 35455,
  "brandId": 1,
  "priceList": 1,
  "startDate": "2020-06-14-00.00.00",
  "endDate": "2020-12-31-23.59.59",
  "price": 35.50
}
```

## 🧪 Tests

### Ejecutar todos los tests
```bash
mvn test
```

### Tecnologías
- Spring Boot 
- Spring Data JPA
- H2 Database
- JUnit + AssertJ
- Mockito