<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="utf-8"/>
  <title>Registrar Empleado</title>
  <link rel="stylesheet"
        href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css"/>

  <style>
    body {
      background-color: #f0f2f5;
    }

    .card {
      max-width: 650px;
      margin: 60px auto;
      border-radius: 1rem;
      box-shadow: 0 5px 20px rgba(0, 0, 0, 0.15);
    }

    .card-header {
      background-color: #007bff;
      color: white;
      text-align: center;
      font-weight: bold;
      font-size: 1.5rem;
      border-top-left-radius: 1rem;
      border-top-right-radius: 1rem;
    }

    .form-label {
      font-weight: 600;
      text-align: right;
    }

    .form-control {
      border-radius: 0.4rem;
    }

    .btn-primary {
      background-color: #007bff;
      border-color: #007bff;
    }

    .btn-primary:hover {
      background-color: #0056b3;
    }

    .text-center {
      margin-top: 25px;
    }

    @media (max-width: 576px) {
      .form-label {
        text-align: left;
      }
    }
  </style>
</head>

<body>
  <div class="card">
    <div class="card-header">
      Registrar Empleado
    </div>
    <div class="card-body">
      <s:actionerror/>
      <s:fielderror/>

      <s:form action="register" method="post" cssClass="mt-3" theme="simple">
        <div class="form-group row align-items-center">
          <label class="col-sm-4 col-form-label">Nombre:</label>
          <div class="col-sm-8">
            <s:textfield name="nombre" cssClass="form-control" placeholder="Ingrese el nombre"/>
          </div>
        </div>

        <div class="form-group row align-items-center">
          <label class="col-sm-4 col-form-label">Correo:</label>
          <div class="col-sm-8">
            <s:textfield name="correo" cssClass="form-control" placeholder="correo@empresa.com"/>
          </div>
        </div>

        <div class="form-group row align-items-center">
          <label class="col-sm-4 col-form-label">Departamento:</label>
          <div class="col-sm-8">
            <s:textfield name="departamento" cssClass="form-control" placeholder="Ingrese el departamento"/>
          </div>
        </div>

        <div class="text-center">
          <s:submit value="Guardar" cssClass="btn btn-primary px-4" theme="simple"/>
          <a href="index.action" class="btn btn-secondary ml-2 px-4">Volver</a>
        </div>
      </s:form>
    </div>
  </div>
</body>
</html>
