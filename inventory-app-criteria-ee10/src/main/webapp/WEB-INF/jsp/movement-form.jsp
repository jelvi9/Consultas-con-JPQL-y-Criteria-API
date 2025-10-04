<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html><head>
  <title>Registrar Movimiento</title>
  <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
</head>
<body class="p-4">
<h3>Registrar Movimiento</h3>
<c:if test="${not empty error}"><div class="alert alert-danger">${error}</div></c:if>

<form method="post" class="row g-3" novalidate>
  <div class="col-md-6">
    <label class="form-label">Producto</label>
    <select class="form-select" name="productId" required>
      <c:forEach items="${products}" var="p">
        <option value="${p.id}">${p.name}</option>
      </c:forEach>
    </select>
  </div>
  <div class="col-md-3">
    <label class="form-label">Tipo</label>
    <select class="form-select" name="type" required>
      <option value="IN">Entrada</option>
      <option value="OUT">Salida</option>
    </select>
  </div>
  <div class="col-md-3">
    <label class="form-label">Cantidad</label>
    <input class="form-control" type="number" min="1" name="quantity" required/>
  </div>
  <div class="col-md-3">
    <label class="form-label">Fecha</label>
    <input class="form-control" type="date" name="date" required/>
  </div>
  <div class="col-md-9">
    <label class="form-label">Motivo</label>
    <input class="form-control" name="reason" maxlength="200"/>
  </div>
  <div class="col-12">
    <button class="btn btn-primary">Guardar</button>
    <a class="btn btn-secondary" href="${pageContext.request.contextPath}/movements">Cancelar</a>
  </div>
</form>
</body></html>
