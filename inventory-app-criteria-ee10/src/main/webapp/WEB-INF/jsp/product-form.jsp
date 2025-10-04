<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html><head>
  <title>Producto</title>
  <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
</head>
<body class="p-4">
<h3>${item==null?'Nuevo':'Editar'} Producto</h3>
<c:if test="${not empty error}"><div class="alert alert-danger">${error}</div></c:if>

<form method="post" class="row g-3" novalidate>
  <input type="hidden" name="id" value="${item.id}"/>
  <div class="col-md-6">
    <label class="form-label">Nombre</label>
    <input class="form-control" name="name" required value="${item.name}"/>
  </div>
  <div class="col-md-3">
    <label class="form-label">Precio</label>
    <input class="form-control" type="number" step="0.01" min="0" name="price" required value="${item.price!=null?item.price:0}"/>
  </div>
  <div class="col-md-3">
    <label class="form-label">Stock actual</label>
    <input class="form-control" type="number" min="0" name="stockActual" required value="${item.stockActual!=null?item.stockActual:0}"/>
  </div>
  <div class="col-md-6">
    <label class="form-label">Categoría</label>
    <select class="form-select" name="categoryId" required>
      <c:forEach items="${categories}" var="c">
        <option value="${c.id}" ${item.category!=null && item.category.id==c.id ? 'selected':''}>${c.name}</option>
      </c:forEach>
    </select>
  </div>
  <div class="col-md-3 form-check mt-4">
    <input id="active" class="form-check-input" type="checkbox" name="active" ${item==null || item.active ? 'checked':''}/>
    <label class="form-check-label" for="active">Activo</label>
  </div>

  <div class="col-12">
    <button class="btn btn-primary">Guardar</button>
    <a class="btn btn-secondary" href="${pageContext.request.contextPath}/products">Cancelar</a>
  </div>
</form>
</body></html>
