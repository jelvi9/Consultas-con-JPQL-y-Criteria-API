<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html><head>
  <title>Productos</title>
  <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
</head>
<body class="p-4">
<h3>Productos</h3>

<form class="row g-2 mb-3" method="get">
  <div class="col-md-3"><input class="form-control" name="q" placeholder="Nombre..." value="${param.q}"/></div>
  <div class="col-md-2">
    <select class="form-select" name="categoryId">
      <option value="">Categoría</option>
      <c:forEach items="${categories}" var="c">
        <option value="${c.id}" ${param.categoryId==c.id?'selected':''}>${c.name}</option>
      </c:forEach>
    </select>
  </div>
  <div class="col-md-2"><input class="form-control" name="pmin" placeholder="Precio mín." value="${param.pmin}"/></div>
  <div class="col-md-2"><input class="form-control" name="pmax" placeholder="Precio máx." value="${param.pmax}"/></div>
  <div class="col-md-2">
    <select class="form-select" name="active">
      <option value="">Activo (todos)</option>
      <option value="1" ${param.active=='1'?'selected':''}>Activos</option>
      <option value="0" ${param.active=='0'?'selected':''}>Inactivos</option>
    </select>
  </div>
  <div class="col-md-2"><input class="form-control" type="date" name="from" value="${param.from}"/></div>
  <div class="col-md-2"><input class="form-control" type="date" name="to"   value="${param.to}"/></div>
  <div class="col-md-2">
    <select class="form-select" name="order">
      <option value="name" ${param.order=='name'?'selected':''}>Orden: Nombre</option>
      <option value="price" ${param.order=='price'?'selected':''}>Precio</option>
      <option value="createdAt" ${param.order=='createdAt'?'selected':''}>Creación</option>
      <option value="stockActual" ${param.order=='stockActual'?'selected':''}>Stock</option>
    </select>
  </div>
  <div class="col-md-2">
    <select class="form-select" name="dir">
      <option value="asc"  ${param.dir!='desc'?'selected':''}>Asc</option>
      <option value="desc" ${param.dir=='desc'?'selected':''}>Desc</option>
    </select>
  </div>
  <div class="col-md-2">
    <select class="form-select" name="size">
      <option ${param.size=='10'?'selected':''}>10</option>
      <option ${param.size=='20'?'selected':''}>20</option>
      <option ${param.size=='50'?'selected':''}>50</option>
      <option ${param.size=='100'?'selected':''}>100</option>
    </select>
  </div>
  <div class="col-md-2"><button class="btn btn-primary w-100">Filtrar</button></div>
  <div class="col-md-2"><a class="btn btn-secondary w-100" href="products">Limpiar</a></div>
  <div class="col-md-2"><a class="btn btn-success w-100" href="products/form">Nuevo</a></div>
</form>

<table class="table table-sm table-hover">
  <thead><tr>
    <th>ID</th><th>Nombre</th><th>Categoría</th><th class="text-end">Precio</th><th class="text-end">Stock</th><th>Activo</th><th></th>
  </tr></thead>
  <tbody>
    <c:forEach items="${items}" var="p">
      <tr>
        <td>${p.id()}</td>
        <td>${p.name()}</td>
        <td>${p.categoryName()}</td>
        <td class="text-end">${p.price()}</td>
        <td class="text-end">${p.stockActual()}</td>
        <td><span class="badge ${p.active()?'bg-success':'bg-secondary'}">${p.active()?'Sí':'No'}</span></td>
        <td class="text-end">
          <a href="products/form?id=${p.id()}" class="btn btn-sm btn-outline-primary">Editar</a>
          <a href="products/form?delete=1&id=${p.id()}" onclick="return confirm('¿Eliminar?')" class="btn btn-sm btn-outline-danger">Eliminar</a>
        </td>
      </tr>
    </c:forEach>
  </tbody>
</table>

<c:set var="totalPages" value="${(total + size - 1) / size}" />
<nav>
  <ul class="pagination">
    <c:forEach begin="0" end="${totalPages-1}" var="i">
      <li class="page-item ${i==page?'active':''}">
        <a class="page-link" href="?${pageContext.request.queryString}&page=${i}">${i+1}</a>
      </li>
    </c:forEach>
  </ul>
</nav>

<a class="btn btn-outline-dark" href="${pageContext.request.contextPath}/">Volver</a>
</body></html>
