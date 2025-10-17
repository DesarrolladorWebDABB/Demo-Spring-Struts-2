# empleados-web

Proyecto demo: Spring MVC + Struts 2 + JdbcTemplate + Oracle (Java 8)

## Estructura
- Backend Spring MVC en `/api/*`
- Presentación legacy con Struts2 y JSPs
- Persistencia con Spring JdbcTemplate

## Requisitos
- Java 8, Maven, Tomcat 8/9
- Oracle DB
- Colocar `ojdbc8.jar` en `TOMCAT_HOME/lib` o en tu repositorio local

## Configuración rápida
1. Crear la tabla con `script.sql`.
2. Editar credenciales en `src/main/webapp/WEB-INF/applicationContext.xml`.
3. `mvn clean package`
4. Copiar `target/empleados-web.war` a Tomcat `webapps` y arrancar Tomcat.
5. Acceder a: `http://localhost:8080/empleados-web/`

## Notas
- Se usa `struts2-spring-plugin` para inyectar beans Spring en Actions.
- En producción, configure JNDI DataSource en Tomcat y actualice `applicationContext.xml`.
- Mejora sugerida: añadir pruebas unitarias y manejo global de excepciones.
