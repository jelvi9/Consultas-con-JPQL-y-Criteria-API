<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html><head>
  <title>Dashboard</title>
  <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
  <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/app.css">
</head>
<body class="p-4">
  <h3 class="mb-3">Dashboard</h3>
  <c:set var="k" value="${kpis}"/>
  <div class="row g-3">
    <div class="col-md-4"><div class="card shadow-sm"><div class="card-body">
      <h6>Total de productos</h6><h3 class="mb-0">${k.totalProducts()}</h3>
    </div></div></div>
    <div class="col-md-4"><div class="card shadow-sm"><div class="card-body">
      <h6>Productos con stock bajo</h6><h3 class="mb-0">${k.lowStock()}</h3>
    </div></div></div>
    <div class="col-md-4"><div class="card shadow-sm"><div class="card-body">
      <h6>Productos inactivos</h6><h3 class="mb-0">${k.inactiveProducts()}</h3>
    </div></div></div>
    <div class="col-md-4"><div class="card shadow-sm"><div class="card-body">
      <h6>Total de categorías</h6><h3 class="mb-0">${k.totalCategories()}</h3>
    </div></div></div>
    <div class="col-md-4"><div class="card shadow-sm"><div class="card-body">
      <h6>Movimientos esta semana</h6><h3 class="mb-0">${k.movementsThisWeek()}</h3>
    </div></div></div>
    <div class="col-md-4"><div class="card shadow-sm"><div class="card-body">
      <h6>Última actualización</h6>
      <div class="mb-0"><c:out value="${k.lastInventoryUpdate()}"/></div>
    </div></div></div>
  </div>
  <hr/>
  <a class="btn btn-outline-primary" href="${pageContext.request.contextPath}/products">Productos</a>
  <a class="btn btn-outline-secondary" href="${pageContext.request.contextPath}/categories">Categorías</a>
  <a class="btn btn-outline-dark" href="${pageContext.request.contextPath}/movements">Movimientos</a>
  <a class="btn btn-outline-success" href="${pageContext.request.contextPath}/config">Config</a>
</body></html>
