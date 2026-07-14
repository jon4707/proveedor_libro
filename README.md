# Proveedores

Gestion de proveedores de libros y solicitudes asociadas.

## Puerto

**8098** | DB: `proveedor`

**Nota:** El codigo fuente esta en `proveedor_libro/libros/`.

## Endpoints

### Proveedores (`/api/v1/proveedor`)

| Metodo | Ruta | Descripcion |
|--------|------|-------------|
| POST | `/api/v1/proveedor` | Crear proveedor |
| GET | `/api/v1/proveedor` | Listar todos |
| GET | `/api/v1/proveedor/{id}` | Obtener por ID |
| PUT | `/api/v1/proveedor/{id}` | Actualizar proveedor |
| DELETE | `/api/v1/proveedor/{id}` | Eliminar proveedor |

### Solicitudes (`/api/v1/solicitudes`)

| Metodo | Ruta | Descripcion |
|--------|------|-------------|
| POST | `/api/v1/solicitudes` | Crear solicitud |
| GET | `/api/v1/solicitudes` | Listar todas |
| GET | `/api/v1/solicitudes/proveedor/{idProveedor}` | Solicitudes de un proveedor |
| GET | `/api/v1/solicitudes/{id}` | Obtener por ID |
| PUT | `/api/v1/solicitudes/{id}` | Actualizar solicitud |
| PATCH | `/api/v1/solicitudes/{id}/estado` | Cambiar estado de solicitud |
| DELETE | `/api/v1/solicitudes/{id}` | Eliminar solicitud |

## Crear proveedor

```json
POST /api/v1/proveedor
{
  "nombre": "Distribuidora Cultural SPA",
  "rut": "76.123.456-7",
  "direccion": "Av. Providencia 789",
  "telefono": "+56222223333",
  "email": "ventas@cultural.cl",
  "fechaRegistro": "2025-06-01",
  "activo": true,
  "solicitudes": []
}
```

## Ejecucion

```cmd
cd proveedor_libro\libros
.\mvnw.cmd spring-boot:run
```
