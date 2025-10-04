<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html><head>
  <title>Movimientos</title>
  <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
</head>
<body class="p-4">
<h3>Movimientos de Stock</h3>

<form class="row g-2 mb-3" method="get">
  <div class="col-md-4">
    <select class="form-select" name="productId">
      <option value="">Producto</option>
      <c:forEach items="${products}" var="p">
        <option value="${p.id}" ${param.productId==p.id?'selected':''}>${p.name}</option>
      </c:forEach>
    </select>
  </div>
  <div class="col-md-2">
    <select class="form-select" name="type">
      <option value="">Tipo</option>
      <option value="IN"  ${param.type=='IN'?'selected':''}>Entrada</option>
      <option value="OUT" ${param.type=='OUT'?'selected':''}>Salida</option>
    </select>
  </div>
  <div class="col-md-2"><input class="form-control" type="date" name="from" value="${param.from}"/></div>
  <div class="col-md-2"><input class="form-control" type="date" name="to"   value="${param.to}"/></div>
  <div class="col-md-2">
    <select class="form-select" name="size">
      <option ${param.size=='10'?'selected':''}>10</option>
      <option ${param.size=='20'?'selected':''}>20</option>
      <option ${param.size=='50'?'selected':''}>50</option>
    </select>
  </div>
  <div class="col-md-2"><button class="btn btn-primary w-100">Filtrar</button></div>
  <div class="col-md-2"><a class="btn btn-success w-100" href="movements/form">Registrar</a></div>
</form>

<table class="table table-sm table-hover">
  <thead><tr><th>Fecha</th><th>Producto</th><th>Tipo</th><th class="text-end">Cantidad</th><th>Motivo</th></tr></thead>
  <tbody>
    <c:forEach items="${items}" var="m">
      <tr>
        <td>${m.date}</td><td>${m.product.name}</td><td>${m.type}</td>
        <td class="text-end">${m.quantity}</td><td>${m.reason}</td>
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
