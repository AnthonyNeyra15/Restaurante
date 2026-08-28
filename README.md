*# Sistema de Gestión de Restaurante*



*## Descripción*



*Sistema de gestión de restaurante desarrollado en Java como proyecto práctico para aplicar conceptos de Programación Orientada a Objetos (POO).*



*El sistema permite gestionar clientes, platos y pedidos. Los pedidos pueden estar asociados a un cliente y contener múltiples detalles, donde cada detalle registra un plato, una cantidad, una observación y el subtotal correspondiente.*



*El proyecto utiliza una aplicación de consola para interactuar con el usuario y almacenar temporalmente la información durante la ejecución del programa.*



*## Funcionalidades*



*### Gestión de clientes*



*\* Registrar clientes.*

*\* Mostrar clientes registrados.*

*\* Buscar clientes mediante su código.*

*\* Actualizar información de clientes.*

*\* Eliminar clientes.*

*\* Validar código de cliente, DNI y número de celular.*

*\* Evitar códigos de cliente y DNI duplicados.*



*### Gestión de platos*



*\* Registrar platos.*

*\* Mostrar platos registrados.*

*\* Buscar platos mediante código.*

*\* Buscar platos mediante nombre.*

*\* Actualizar información de platos.*

*\* Eliminar platos.*

*\* Registrar precio y categoría del plato.*

*\* Evitar códigos y nombres de platos duplicados.*



*### Gestión de pedidos*



*\* Registrar pedidos asociados a un cliente existente.*

*\* Generar un código único para cada pedido.*

*\* Agregar múltiples detalles a un mismo pedido.*

*\* Mostrar pedidos registrados.*

*\* Buscar pedidos mediante su código.*

*\* Actualizar información del pedido.*

*\* Eliminar pedidos.*

*\* Permitir actualizar el cliente o los detalles de un pedido.*



*### Gestión de detalles del pedido*



*Cada pedido puede contener varios detalles. Cada detalle incluye:*



*\* Plato seleccionado.*

*\* Cantidad solicitada.*

*\* Observaciones.*

*\* Subtotal calculado automáticamente a partir del precio del plato y la cantidad.*



*## Tecnologías utilizadas*



*\* Java*

*\* Apache NetBeans*

*\* Maven*

*\* `ArrayList`*

*\* Programación Orientada a Objetos (POO)*

*\* Aplicación de consola*



*## Conceptos de POO aplicados*



*Durante el desarrollo se aplicaron diferentes conceptos de Programación Orientada a Objetos:*



*### Encapsulamiento*



*Los atributos de las clases se mantienen privados y se utilizan métodos `get` y `set` para acceder o modificar la información cuando corresponde.*



*### Herencia*



*La clase `Cliente` hereda de la clase `Persona`, reutilizando los atributos y métodos relacionados con la información personal.*



*```text*

*Persona*

&#x20;  *│*

&#x20;  *└── Cliente*

*```*



*### Composición y relaciones entre objetos*



*La clase `Pedido` mantiene una relación con `Cliente` y contiene una colección de objetos `DetallePedido`.*



*A su vez, cada `DetallePedido` mantiene una referencia a un objeto `Plato`.*



*```text*

*Cliente*

&#x20;  *│*

&#x20;  *│*

*Pedido*

&#x20;  *│*

&#x20;  *└── DetallePedido*

&#x20;           *│*

&#x20;           *└── Plato*

*```*



*### Separación de responsabilidades*



*El proyecto divide las operaciones en diferentes clases de sistema:*



*\* `SistemaCliente`*

*\* `SistemaPlato`*

*\* `SistemaPedido`*

*\* `SistemaDetallePedido`*

*\* `Validaciones`*



*Esto permite separar la gestión de cada parte del sistema y reutilizar determinadas operaciones.*



*## Estructura principal del proyecto*



*```text*

*src/*

*└── main/*

&#x20;   *└── java/*

&#x20;       *└── com/*

&#x20;           *└── mycompany/*

&#x20;               *└── restaurante/*

&#x20;                   *├── Cliente.java*

&#x20;                   *├── DetallePedido.java*

&#x20;                   *├── Main.java*

&#x20;                   *├── Pedido.java*

&#x20;                   *├── Persona.java*

&#x20;                   *├── Plato.java*

&#x20;                   *├── SistemaCliente.java*

&#x20;                   *├── SistemaDetallePedido.java*

&#x20;                   *├── SistemaPedido.java*

&#x20;                   *├── SistemaPlato.java*

&#x20;                   *└── Validaciones.java*

*```*



*## Validaciones*



*El sistema incorpora validaciones para controlar los datos ingresados por el usuario.*



*Entre ellas:*



*\* Formato de códigos de cliente.*

*\* Formato de códigos de plato.*

*\* Formato de códigos de pedido.*

*\* DNI de 8 dígitos.*

*\* Número de celular de 9 dígitos que comienza con `9`.*

*\* Precios mayores que cero.*

*\* Cantidades mayores que cero.*

*\* Selección válida de categorías.*

*\* Control de códigos duplicados.*

*\* Control de DNI duplicados.*

*\* Control de nombres de platos duplicados.*



*## Cómo ejecutar el proyecto*



*1. Clonar o descargar el repositorio.*

*2. Abrir el proyecto en Apache NetBeans.*

*3. Verificar que el proyecto utilice una versión compatible del JDK.*

*4. Ejecutar la clase `Main`.*

*5. Utilizar las opciones disponibles en el menú o flujo de ejecución del sistema.*



*## Almacenamiento de información*



*Actualmente el sistema utiliza `ArrayList` para almacenar la información durante la ejecución.*



*Esto significa que los datos no se mantienen después de cerrar el programa.*



*Como mejora futura, se plantea incorporar una base de datos para permitir la persistencia de clientes, platos y pedidos.*



*## Aprendizajes*



*Este proyecto fue desarrollado como práctica para reforzar conocimientos de Programación Orientada a Objetos en Java.*



*Entre los principales aprendizajes se encuentran:*



*\* Creación y relación entre clases.*

*\* Uso de constructores.*

*\* Encapsulamiento.*

*\* Herencia.*

*\* Uso de `ArrayList`.*

*\* Manejo de objetos dentro de colecciones.*

*\* Relaciones entre diferentes objetos.*

*\* Implementación de operaciones CRUD.*

*\* Validación de datos.*

*\* Búsqueda y eliminación de objetos.*

*\* Actualización de objetos existentes.*

*\* Organización de responsabilidades entre diferentes clases.*



*## Mejoras futuras*



*Algunas funcionalidades que podrían incorporarse posteriormente son:*



*\* Implementar persistencia mediante una base de datos.*

*\* Incorporar un sistema de mesas.*

*\* Agregar estados para los pedidos.*

*\* Implementar cálculo del total completo del pedido.*

*\* Mejorar las validaciones de observaciones.*

*\* Incorporar una interfaz gráfica o una aplicación web.*

*\* Separar el acceso a datos de la lógica del sistema mediante una arquitectura más estructurada.*



*## Autor*



*\*\*Anthony Paolo Neyra\*\**



*Proyecto desarrollado con fines académicos y de aprendizaje.*



