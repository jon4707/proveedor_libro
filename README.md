# Proveedores — Gestion de Proveedores y Solicitudes

## Que es

Administra la red de proveedores de libros de la libreria y las solicitudes de compra que las sucursales les hacen. Piensa en este servicio como el departamento de compras: sabe con quien compramos, y que les hemos pedido.

## Los proveedores

Cada proveedor es un distribuidor o importador de libros. Registra su identificacion legal (RUT chileno), datos de contacto, y si esta activo o no. Los proveedores de ejemplo son "Distribuidora Cultural SPA" e "Importadora de Libros Ltda".

Al eliminar un proveedor, **se eliminan tambien todas sus solicitudes** (cascade).

## Las solicitudes

Una solicitud es un pedido de libros que una sucursal hace a un proveedor. Registra que sucursal pide, cuantos libros, y en que estado esta el pedido.

### Ciclo de vida de una solicitud

```
pendiente --> enviada --> recibida
                      \-> aceptada
                      \-> rechazada
```

| Estado | Que significa |
|--------|--------------|
| `pendiente` | La sucursal hizo el pedido, el proveedor aun no lo despacha. |
| `enviada` | El proveedor despacho los libros. |
| `recibida` | La sucursal confirmo que le llego todo. |
| `aceptada` | El pedido fue aceptado/despues de revision. |
| `rechazada` | El pedido fue rechazado. |

### Nota importante

Las transiciones de estado no estan validadas en codigo — se puede cambiar de cualquier estado a cualquier otro. Esto es un area de mejora pendiente.

## Como se integra

**Sucursal** (:8086) tiene un sistema de "solicitudes de reposicion" que esta disenado para conectarse con este servicio. Cuando una sucursal se queda sin stock, genera una solicitud que deberia llegar aqui. Esta integracion aun no esta conectada en codigo.

**Envios** (:8084) podria crear envios tipo `envio_proveedor` cuando un proveedor confirma el despacho de una solicitud.

## Ejecutar

```cmd
cd proveedor_libro\libros
.\mvnw.cmd spring-boot:run
```

Puerto: **8098** | DB: `proveedor`

## Endpoints

**Proveedores** (`/api/v1/proveedor`):
- `POST /` — Crear proveedor
- `GET /` — Listar todos
- `GET /{id}` — Ver por ID
- `PUT /{id}` — Actualizar proveedor
- `DELETE /{id}` — Eliminar proveedor (elimina sus solicitudes)

**Solicitudes** (`/api/v1/solicitudes`):
- `POST /` — Crear solicitud
- `GET /` — Listar todas
- `GET /proveedor/{id}` — Solicitudes de un proveedor
- `GET /{id}` — Ver por ID
- `PUT /{id}` — Actualizar solicitud
- `PATCH /{id}/estado?estado=` — Cambiar estado
- `DELETE /{id}` — Eliminar solicitud
