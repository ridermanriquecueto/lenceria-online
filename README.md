## ¿Cómo compilar y correr el proyecto?

1. Asegúrate de tener instalado:
	- Java 17 o superior
	- Maven
	- MySQL

2. Configura la base de datos MySQL:
	- Crea una base de datos llamada `lenceria` (o el nombre que prefieras).
	- Edita el archivo `src/main/resources/application.properties` con tus credenciales de MySQL:

	  ```properties
	  spring.datasource.url=jdbc:mysql://localhost:3306/lenceria
	  spring.datasource.username=TU_USUARIO
	  spring.datasource.password=TU_PASSWORD
	  ```

3. Compila y ejecuta el proyecto:

	```bash
	./mvnw spring-boot:run
	```
	o en Windows:
	```bash
	mvnw.cmd spring-boot:run
	```

4. Accede a la app en tu navegador:
	- Cliente: [http://localhost:8080](http://localhost:8080)
	- Admin: [http://localhost:8080/admin/login](http://localhost:8080/admin/login)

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

## ¿Cómo clonar este repositorio?

1. Abre una terminal y navega a la carpeta donde quieras descargar el proyecto.
2. Ejecuta:

	```bash
	git clone https://github.com/ridermanriquecueto/lenceria-online.git
	```

3. Ingresa a la carpeta del proyecto:

	```bash
	cd lenceria-online
	```

4. ¡Listo! Ya puedes abrirlo en tu IDE favorito y comenzar a trabajar.

---

> Proyecto desarrollado para aprendizaje, práctica profesional y despliegue en producción real.
