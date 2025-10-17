<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Error - Sistema de Empleados</title>
    <link rel="stylesheet" 
          href="https://maxcdn.bootstrapcdn.com/bootstrap/4.0.0/css/bootstrap.min.css" />
</head>
<body class="bg-light">
<div class="container mt-5">
    <div class="card border-danger shadow-lg">
        <div class="card-header bg-danger text-white">
            <h4><i class="fa fa-exclamation-triangle"></i> Ha ocurrido un error</h4>
        </div>
        <div class="card-body">
            <p class="lead">
                Lamentamos los inconvenientes. Ocurrió un error al procesar su solicitud.
            </p>
            <p><strong>Detalles:</strong></p>
            <div class="alert alert-warning">
                ${actionErrors[0]}
            </div>
            <a href="<s:url action='index' />" class="btn btn-primary">Volver al inicio</a>
        </div>
    </div>
</div>

<!-- Opcional: ícono de error -->
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
</body>
</html>
