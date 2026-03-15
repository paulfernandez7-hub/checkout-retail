# Checkout Retail con Promociones y Medios de Pago

Este proyecto implementa un servicio de checkout para un sistema de retail utilizando Spring Boot.
El objetivo es procesar un carrito de compras aplicando promociones y descuentos por medio de pago,
calculando el total final y mostrando el desglose de los descuentos aplicados.

------------------------------------------------------------------------

## Requisitos

-   Java 21
-   Maven 3.8+

------------------------------------------------------------------------

## Tecnologías utilizadas

-   Java 21
-   Spring Boot
-   Maven
-   REST API

------------------------------------------------------------------------

## Funcionalidades

-   Cálculo del subtotal del carrito.
-   Aplicación de descuentos por promoción.
-   Aplicación de descuentos por medio de pago.
-   Desglose de descuentos aplicados.
-   Cálculo del total final del checkout.
-   Simulación de confirmación del pago.

------------------------------------------------------------------------

## Arquitectura

El proyecto sigue una arquitectura simple basada en capas:

Controller → Service → Estrategias → Model

### Controller

Responsable de exponer los endpoints REST.

CheckoutController

### Service

Contiene la lógica principal del checkout y el acceso al catálogo de productos.

CheckoutService
CatalogoService

### Promociones (Strategy Pattern)

Las promociones se implementan mediante el patrón Strategy para permitir agregar nuevas reglas de descuento sin modificar la lógica principal del sistema.

IEstrategiaPromocion
### Medios de Pago (Strategy Pattern)

Los descuentos por medio de pago también se implementan usando el patrón Strategy para permitir extender fácilmente el sistema con nuevos medios de pago.

IEstrategiaPago

### Modelos

Representan las entidades utilizadas en el sistema.

Producto
ItemCarrito
CarritoRequest
DescuentoAplicado
CheckoutResponse

### Decisiones de diseño

Se utilizó el patrón Strategy para implementar tanto las promociones como los medios de pago.
Esto permite extender el sistema agregando nuevas reglas de descuento sin modificar el servicio principal de checkout.

Por ejemplo:

Nuevas promociones pueden agregarse implementando IEstrategiaPromocion.

Nuevos medios de pago pueden agregarse implementando IEstrategiaPago.

------------------------------------------------------------------------

## Endpoint principal

### Verificación del servicio

GET /checkout/ping

Respuesta: ok

------------------------------------------------------------------------

### Procesar checkout

POST /checkout

#### Request

{ "items": \[ { "productoId": "P1", "cantidad": 2 }, { "productoId":
"P2", "cantidad": 1 } \], "medioPago": "DEBITO" }

------------------------------------------------------------------------

### Response

{ "subtotal": 400.0, "descuentos": \[ { "tipo": "PROMOCION",
"descripcion": "Descuento del 10% por promoción", "monto": 40.0 }, {
"tipo": "MEDIO_PAGO", "descripcion": "Descuento del 10% por pago con
débito", "monto": 36.0 } \], "totalDescuentos": 76.0, "totalFinal":
324.0, "medioPago": "DEBITO", "estado": "CONFIRMADO" }

------------------------------------------------------------------------

## Cómo ejecutar el proyecto

Clonar el repositorio

git clone `<repo>`{=html}

Entrar al proyecto

cd retail

Compilar

mvn clean install

Ejecutar

mvn spring-boot:run

La aplicación quedará disponible en: http://localhost:8080

------------------------------------------------------------------------

## Pruebas

El endpoint puede probarse utilizando herramientas como Postman o Insomnia.

Método: POST
URL http://localhost:8080/checkout

Headers: Content-Type: application/json

Body → raw → JSON

{
  "items": [
    {
      "productoId": "P1",
      "cantidad": 2
    },
    {
      "productoId": "P2",
      "cantidad": 1
    }
  ],
  "medioPago": "DEBITO"
}



------------------------------------------------------------------------

