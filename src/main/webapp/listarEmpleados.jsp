<%@ taglib prefix="s" uri="/struts-tags" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="utf-8"/>
  <title>Lista de Empleados</title>
  <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css"/>
</head>
<body class="container">
  <div class="py-4">
    <h2>Empleados</h2>
    <table class="table table-striped">
      <thead><tr><th>ID</th><th>Nombre</th><th>Correo</th><th>Departamento</th></tr></thead>
      <tbody>
        <s:iterator value="employees">
          <tr>
            <td><s:property value="id"/></td>
            <td><s:property value="nombre"/></td>
            <td><s:property value="correo"/></td>
            <td><s:property value="departamento"/></td>
          </tr>
        </s:iterator>
      </tbody>
    </table>
    <a href="registerForm.action" class="btn btn-primary">Registrar nuevo</a>
    <a href="index.action" class="btn btn-link">Inicio</a>
  </div>
</body>
</html>
