<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html><head>
  <title>Categoría</title>
  <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
</head>
<body class="p-4">
<h3>${item==null?'Nueva':'Editar'} Categoría</h3>
<form method="post" class="row g-3" novalidate>
  <input type="hidden" name="id" value="${item.id}"/>
  <div class="col-md-6">
    <label class="form-label">Nombre</label>
    <input class="form-control" name="name" required value="${item.name}"/>
  </div>
  <div class="col-md-3 form-check mt-4">
    <input id="active" class="form-check-input" type="checkbox" name="active" ${item==null || item.active ? 'checked':''}/>
    <label class="form-check-label" for="active">Activa</label>
  </div>
  <div class="col-12">
    <button class="btn btn-primary">Guardar</button>
    <a class="btn btn-secondary" href="${pageContext.request.contextPath}/categories">Cancelar</a>
  </div>
</form>
</body></html>
