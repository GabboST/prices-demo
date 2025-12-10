# prices-demo

# Pricing Service - Arquitectura Hexagonal

## 📋 Descripción

Servicio REST de consulta de precios implementado con Spring Boot y Arquitectura Hexagonal (Puertos y Adaptadores).

## 🏗️ Arquitectura

### Estructura del Proyecto

```
src/main/java/com/inditex/pricing/
├── domain/                          # Capa de Dominio
│   ├── model/
│   │   ├── Price.java              # Entidad de dominio
│   │   └── PriceQuery.java         # Value Object
│   └── port/
│       ├── in/
│       │   └── GetPriceUseCase.java    # Puerto de entrada
│       └── out/
│           └── PriceRepositoryPort.java # Puerto de salida
│
├── application/                     # Capa de Aplicación
│   └── service/
│       └── PriceService.java       # Implementación del caso de uso
│
└── infrastructure/                  # Capa de Infraestructura
    └── adapter/
        ├── in/
        │   └── rest/
        │       ├── PriceController.java
        │       ├── dto/
        │       │   ├── PriceRequest.java
        │       │   └── PriceResponse.java
        │       └── mapper/
        │           └── PriceRestMapper.java
        └── out/
            └── persistence/
                ├── PriceRepositoryAdapter.java
                ├── entity/
                │   └── PriceEntity.java
                ├── repository/
                │   └── PriceJpaRepository.java
                └── mapper/
                    └── PriceMapper.java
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

### GET /api/v1/prices

Consulta el precio aplicable según fecha, producto y marca.

**Parámetros:**
- `applicationDate`: Fecha de aplicación (formato: yyyy-MM-dd-HH.mm.ss)
- `productId`: ID del producto
- `brandId`: ID de la marca

**Ejemplo:**
```bash
curl "http://localhost:8080/api/v1/prices?applicationDate=2020-06-14-10.00.00&productId=35455&brandId=1"
```

**Respuesta exitosa (200):**
```json
{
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