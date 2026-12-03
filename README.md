# ikea

Diseño de Software.

Simulación de una tienda de muebles tipo ikea, donde el cliente puede comprar productos, realizar pedidos en la cafetería y completar el proceso de compra.

## Patrones de diseño

Se han utilizado distintos patrones de diseño para organizar la lógica:

1. **Singleton**. Garantiza una única instancia de `Ikea` y `Almacen`.
2. **Abstract Factory**. Permite crear distintas familias de productos.
3. **Factory Method**. Gestiona la creación de productos concretos.
4. **Facade**. Simplifica el acceso a la lógica de los productos y la cafetería.
5. **Template Method**. Define los pasos del montaje de los productos.
6. **State**. Controla los distintos estados del proceso de compra.
7. **Observer**. Gestiona las notificaciones y la generación de tickets.
8. **Strategy**. Permite cambiar los métodos de pago y notificación.
9. **Adapter**. Adapta los productos de cafetería y los formatos de los tickets.
10. **Decorator**. Añade distintas ventajas de membresía al cliente.

## Funcionalidades adicionales

Generación aleatoria de los atributos de los productos, gestión de carritos de artículos y cafetería y generación de tickets en formato txt y csv.

## Autores

1. Beatriz Cejas-Fuentes ([@beatriz3cfv](https://github.com/beatriz3cfv))
2. Enrique Herranz ([@Enrique-HA](https://github.com/Enrique-HA))
3. Iván García-Romero ([@IvanGPR](https://github.com/IvanGPR))
4. Marta Martín ([@Maarta-MM](https://github.com/Maarta-MM))
5. Valeria Arcila ([@valarcila](https://github.com/valarcila))
