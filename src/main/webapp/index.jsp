<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="utf-8"/>
  <title>Empleados - Inicio</title>
  <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css"/>
</head>
<body class="container">
  <div class="py-5 text-center">
    <h1>Empleados - Aplicación Demo</h1>
    <p class="lead">Spring + Struts 2 + JdbcTemplate (Oracle)</p>
    <s:a action="registerForm" cssClass="btn btn-primary">Registrar empleado</s:a>
    <s:a action="list" cssClass="btn btn-secondary">Listar empleados</s:a>
  </div>
</body>
</html>

