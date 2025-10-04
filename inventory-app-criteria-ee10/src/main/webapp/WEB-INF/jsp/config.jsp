<%@ page contentType="text/html; charset=UTF-8" %>
<html><head>
  <title>Configuración</title>
  <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
</head>
<body class="p-4">
<h3>Umbral de Stock Bajo</h3>
<form method="post" class="row g-3">
  <div class="col-md-3">
    <input class="form-control" type="number" min="1" name="threshold" value="${threshold}"/>
  </div>
  <div class="col-md-3"><button class="btn btn-primary">Guardar</button></div>
  <div class="col-md-3"><a class="btn btn-secondary" href="${pageContext.request.contextPath}/">Volver</a></div>
</form>
</body></html>
