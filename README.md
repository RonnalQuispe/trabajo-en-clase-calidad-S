
# Order Management System – Aplicación de SOLID

## 1. Información del equipo

- Grupo:
- Integrantes:
  - tipan 
  - Morales
  - Quispe
  

## 2. Objetivo

Mejorar el diseño del proyecto Order Management System mediante
la aplicación de los cinco principios SOLID, conservando su
comportamiento funcional.

## 3. Aplicación de los principios SOLID

La siguiente tabla describe el estado del código actual. Las soluciones marcadas como pendientes son propuestas de mejora y todavía no deben considerarse implementadas.

| Principio | Violación identificada | Solución implementada | Beneficio obtenido |
|-----------|------------------------|-----------------------|--------------------|
| SRP       | `OrderService` coordina el pedido, decide el tratamiento del pago diferido, genera la factura y envía la notificación. | Pendiente: extraer la generación de facturas y mantener cada responsabilidad en su componente correspondiente. | Facilita mantener y probar cada tarea por separado. |
| OCP       | `DiscountCalculator` usa condiciones para `REGULAR` y `PREMIUM`; agregar otro tipo de descuento requiere modificar esa clase. `OrderService` también comprueba `DeferredPayment` con `instanceof`. | Pendiente: extender las reglas mediante estrategias de descuento y contratos de pago, evitando agregar condiciones al servicio. | Permite agregar reglas y tipos de pago con menos cambios al código existente. |
| LSP       | `DeferredPayment.pay` devuelve `0`, aunque el contrato de `Payment.pay` indica que se cobra el importe completo. | Pendiente: definir un contrato de pago que represente correctamente pagos inmediatos y diferidos, y eliminar la comprobación por tipo concreto. | Permite sustituir implementaciones de pago sin contradecir el contrato esperado. |
| ISP       | `NotificationService` exige email, SMS y push; `EmailNotification` no soporta SMS ni push y lanza `UnsupportedOperationException`. | Pendiente: separar las capacidades de notificación en interfaces más pequeñas. | Evita obligar a una implementación a ofrecer operaciones que no soporta. |
| DIP       | `OrderService` instancia directamente `MemoryOrderRepository`, `DiscountCalculator` y `EmailNotification`. | Pendiente: recibir las dependencias mediante abstracciones e inyección en el constructor. | Facilita sustituir dependencias y probar el servicio con implementaciones alternativas. |

## 4. Verificación funcional

`PASS` indica que la comprobación está implementada y verificada. `FAIL` indica que la funcionalidad no está implementada o no está cubierta por el proyecto actual.

| Comprobación | Resultado (PASS / FAIL) |
|--------------|-------------------------|
| Compilación y ejecución | PASS |
| 12 pruebas: 8 originales y 4 de validación de datos | PASS |
| Descuento VIP del 20 % | FAIL |
| Pago inmediato y diferido | PASS |
| Generación de facturas y notificaciones | PASS |
| Funcionamiento con un repositorio alternativo | FAIL |

## 5. Conclusión grupal

La mejora verificada en esta versión es la validación de los datos de las órdenes: se rechazan identificadores y tipos de cliente vacíos o formados solo por espacios. Cuatro pruebas nuevas cubren estos casos y las ocho pruebas originales siguen pasando. La revisión también identifica mejoras pendientes para aplicar SOLID; por ello, no se afirma que las cinco refactorizaciones SOLID ya estén implementadas.

Máximo 100 palabras.

## 6. Instrucciones de ejecución

Consultar el archivo GUIA_EJECUCION.md.

Si la refactorización requiere cambios en los comandos de
compilación o ejecución, actualizar dicho archivo.
