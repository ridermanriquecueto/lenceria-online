# SportRyder Lencería

SportRyder Lencería es una tienda online moderna y profesional para la venta de lencería, desarrollada con Java Spring Boot, Thymeleaf y Bootstrap 5. El proyecto está pensado para brindar una experiencia de compra intuitiva, visualmente atractiva y robusta tanto para clientes como para administradores.

## Características principales

- **Catálogo de productos**: Visualización de productos destacados, en oferta y búsqueda por categorías.
- **Carrito de compras**: Añadir, quitar, aumentar/disminuir cantidad, validación de stock y precios en tiempo real.
- **Checkout profesional**: Resumen del pedido, validación de stock y precios antes de finalizar la compra, formulario de datos del cliente y selección de método de pago.
- **Comprobante de compra**: Página de confirmación robusta que muestra el resumen real del pedido realizado.
- **Panel de administración**: CRUD de productos, gestión de pedidos, visualización de detalles y estados de cada pedido.
- **Diseño moderno**: Paleta de colores profesional, responsive, accesible y visualmente atractivo.
- **Validaciones y feedback**: Mensajes claros ante errores de stock, precios, o acciones no válidas.

## Tecnologías utilizadas
- Java 17+ (Spring Boot)
- Thymeleaf (plantillas HTML)
- Bootstrap 5 (estilos y responsive)
- MySQL (persistencia de datos)
- Maven (gestión de dependencias)

## Estructura del proyecto
- `/src/main/java/com/sportryder/lenceria/` - Código fuente (controladores, modelos, servicios, repositorios)
- `/src/main/resources/templates/` - Vistas Thymeleaf (HTML)
- `/src/main/resources/static/` - Archivos estáticos (CSS, JS, imágenes)

## ¿Cómo funciona?
1. El usuario navega el catálogo, agrega productos al carrito y finaliza la compra.
2. El sistema valida stock y precios en cada paso, mostrando mensajes claros si hay cambios.
3. Al finalizar la compra, se genera un comprobante profesional y se registra el pedido en la base de datos.
4. El administrador puede gestionar productos y pedidos desde el panel de administración.

## Objetivo
Brindar una plataforma de e-commerce de lencería robusta, moderna y fácil de usar, adaptable a cualquier negocio de indumentaria.

---

> Proyecto desarrollado para aprendizaje, práctica profesional y despliegue en producción real.
