# FinPay-

Microservicio backend para procesamiento de pagos QR en una plataforma fintech. El proyecto usa Spring Boot, arquitectura limpia, JPA, H2 para sandbox local, OpenAPI/Swagger y un adaptador simulado de Niubiz para demostrar flujos de pago realistas sin depender de credenciales privadas.

## Propuesta tecnica

- Arquitectura por capas: `domain`, `application` e `infrastructure`.
- Casos de uso explicitos: crear pagos, consultar pagos y procesar transacciones.
- Puertos y adaptadores para persistencia y gateway de pagos.
- Persistencia transaccional con JPA e indices sobre referencias, comercios y estados.
- Validacion de requests con Bean Validation.
- Respuestas API estandarizadas y manejo centralizado de errores.
- Gateway Niubiz sandbox simulado con latencia, aprobaciones, rechazos y limites de importe.
- Documentacion interactiva con Swagger/OpenAPI.

## Stack

- Java 17
- Spring Boot 4
- Spring Web MVC
- Spring Data JPA
- H2 Database
- Lombok
- Springdoc OpenAPI
- Maven Wrapper

## Ejecutar localmente

```bash
./mvnw spring-boot:run
```

La API queda disponible en:

- API base: `http://localhost:8080/api/v1`
- Swagger UI: `http://localhost:8080/swagger-ui.html`
- OpenAPI JSON: `http://localhost:8080/v3/api-docs`
- H2 console: `http://localhost:8080/h2-console`

Credenciales H2:

- JDBC URL: `jdbc:h2:mem:finpay`
- User: `sa`
- Password: vacio

## Probar el flujo

### 1. Crear un pago QR

```bash
curl -X POST http://localhost:8080/api/v1/payments \
  -H "Content-Type: application/json" \
  -H "X-User: merchant_user" \
  -d '{
    "merchantId": 1001,
    "amount": 150.00,
    "currency": "PEN",
    "description": "Purchase at FinStore #4821"
  }'
```

Respuesta esperada:

```json
{
  "success": true,
  "message": "Payment created successfully",
  "data": {
    "referenceId": "7f0f4a59-82a2-4e67-a0f3-1b0e4d9f1f63",
    "merchantId": 1001,
    "amount": 150.00,
    "currency": "PEN",
    "description": "Purchase at FinStore #4821",
    "qrCode": "QR-1001-150.00-AB12CD34",
    "status": "PENDING",
    "createdBy": "merchant_user"
  }
}
```

### 2. Consultar el pago

```bash
curl http://localhost:8080/api/v1/payments/{referenceId}
```

### 3. Procesar el pago en el gateway simulado

```bash
curl -X POST http://localhost:8080/api/v1/payments/{referenceId}/process
```

Respuesta aprobada:

```json
{
  "success": true,
  "message": "Payment processed successfully",
  "data": {
    "paymentReferenceId": "7f0f4a59-82a2-4e67-a0f3-1b0e4d9f1f63",
    "gatewayTransactionId": "NB-4F9A7C21B883",
    "amount": 150.00,
    "status": "APPROVED",
    "gatewayResponseCode": "00",
    "gatewayResponseMessage": "Transaction approved"
  }
}
```

### 4. Forzar rechazo por limite

El gateway simulado rechaza importes mayores a `9999.99`.

```bash
curl -X POST http://localhost:8080/api/v1/payments \
  -H "Content-Type: application/json" \
  -d '{
    "merchantId": 1001,
    "amount": 12000.00,
    "currency": "PEN",
    "description": "High value checkout"
  }'
```

Luego procesa el `referenceId` generado:

```bash
curl -X POST http://localhost:8080/api/v1/payments/{referenceId}/process
```

### 5. Listar pagos

```bash
curl "http://localhost:8080/api/v1/payments?page=0&size=10"
curl "http://localhost:8080/api/v1/payments/merchant/1001?page=0&size=10"
```

## Verificacion

```bash
./mvnw test
```

Estado actual: la suite de tests levanta el contexto Spring completo con H2 y pasa correctamente.
