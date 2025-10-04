# Inventory App (Jakarta EE 10, Criteria API)

## Requisitos
- JDK 21+ (funciona en JDK 24 con `--release 21`)
- Maven 3.9+
- WildFly 37+ con datasource `InventoryDS` apuntando a tu DB (PostgreSQL/MariaDB)

## Build & Deploy
```bash
mvn clean package
# despliega target/inventory-app.war en WildFly
```

## Endpoints
- `/` Dashboard (tarjetas sin gráficas)
- `/products` CRUD + filtros (Criteria API), paginación y orden.
- `/categories` CRUD
- `/movements` Listado + filtros; `/movements/form` para registrar Entrada/Salida (actualiza stock y valida no negativo)
- `/config` Cambiar umbral de low stock

## Casos de prueba
- Salida que deja stock negativo → debe fallar con mensaje.
- Producto inactivo + salida (bloqueada).
- Validaciones: nombre vacío, precio/stock negativos.
- Filtros combinados en productos y movimientos.
