<%@ taglib prefix="s" uri="/struts-tags" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="utf-8"/>
  <title>Registrar Empleado</title>
  <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css"/>
</head>
<body class="container">
  <div class="py-4">
    <h2>Registrar Empleado</h2>
    <s:actionerror/>
    <s:fielderror/>
    <s:form action="register" method="post" cssClass="mt-3">
      <div class="form-group">
        <label>Nombre</label>
        <s:textfield name="nombre" cssClass="form-control"/>
      </div>
      <div class="form-group">
        <label>Correo</label>
        <s:textfield name="correo" cssClass="form-control"/>
      </div>
      <div class="form-group">
        <label>Departamento</label>
        <s:textfield name="departamento" cssClass="form-control"/>
      </div>
      <s:submit value="Guardar" cssClass="btn btn-primary"/>
    </s:form>
    <a href="index.action" class="btn btn-link mt-3">Volver</a>
  </div>
</body>
</html>
