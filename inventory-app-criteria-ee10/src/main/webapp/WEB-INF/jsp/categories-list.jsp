<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://jakarta.ee/jsp/jstl/core" %>
<html><head>
  <title>Categorías</title>
  <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
</head>
<body class="p-4">
<h3>Categorías</h3>
<a class="btn btn-success mb-3" href="categories/form">Nueva</a>

<table class="table table-sm table-hover">
  <thead>
  <tr><th>ID</th><th>Nombre</th><th>Activa</th><th class="text-end"></th></tr>
  </thead>
  <tbody>
  <c:forEach items="${items}" var="c">
    <tr>
      <td>${c.id}</td>
      <td>${c.name}</td>
      <td><span class="badge ${c.active ? 'bg-success' : 'bg-secondary'}">${c.active ? 'Sí' : 'No'}</span></td>
      <td class="text-end">
        <a class="btn btn-sm btn-outline-primary" href="categories/form?id=${c.id}">Editar</a>
        <a class="btn btn-sm btn-outline-danger"
           href="categories/form?delete=1&id=${c.id}"
           onclick="return confirm('¿Eliminar?')">Eliminar</a>
      </td>
    </tr>
  </c:forEach>
  </tbody>
</table>

<a class="btn btn-outline-dark" href="${pageContext.request.contextPath}/">Volver</a>
</body></html>
