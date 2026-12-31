# Avistamiento de Aves

Aplicación de escritorio en **Java (Swing)** con persistencia en **MySQL (JDBC)** para la gestión y registro de avistamientos de aves, estructurada bajo una arquitectura en capas y principios de Programación Orientada a Objetos (herencia y separación de responsabilidades).

## Características principales

- Registro y gestión de avistamientos (CRUD completo).
- Diferenciación de registros mediante modelos especializados (`A_Acuaticos` y `A_Terrestre` a partir de `Avistamiento`).
- Conexión a base de datos MySQL con manejo de excepciones (`ClassNotFoundException` y `SQLException`) y cierre controlado de conexiones.
- Arquitectura organizada en capas (`Controllers`, `Services`, `Repositories`, `Models`, `DB`, `Views`).

## Tecnologías utilizadas

- **Java** (JDK / Swing)
- **MySQL**
- **JDBC** (`mysql-connector-j`)
- **Apache NetBeans**

## Estructura del proyecto

```text
Avistamiento_aves/
└── src/
    ├── Controllers/   # Controladores que coordinan la lógica entre vista y servicios
    ├── DB/            # Configuración y manejo de la conexión JDBC (Database.java)
    ├── Models/        # Entidades del dominio (Avistamiento, A_Acuaticos, A_Terrestre)
    ├── Repositories/  # Acceso a datos y consultas SQL
    ├── Services/      # Lógica de negocio
    ├── Views/         # Interfaz gráfica (Swing)
    └── Main.java      # Punto de entrada de la aplicación