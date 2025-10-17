package com.blautech.empleados.test;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.FileSystemXmlApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

public class TestConnection {
    public static void main(String[] args) {
        System.out.println("🔍 Verificando conexión a Oracle...");

        try {
            // Ruta relativa al proyecto: apunta al archivo en WEB-INF
            String configPath = "src/main/webapp/WEB-INF/applicationContext.xml";

            ApplicationContext context = new FileSystemXmlApplicationContext(configPath);

            JdbcTemplate jdbcTemplate = context.getBean(JdbcTemplate.class);
            Integer count = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM EMPLEADOS", Integer.class);

            System.out.println("✅ Conexión exitosa. Total empleados en BD: " + count);
            ((FileSystemXmlApplicationContext) context).close();

        } catch (Exception e) {
            System.err.println("❌ Error al conectar a Oracle: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
