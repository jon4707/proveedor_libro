package proveedores.libros.dto;

import java.sql.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import proveedores.libros.model.EstadoSolicitud;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SolicitudDTO {
    private Long id;
    private Long idSucursal;
    private Date fechaSolicitud;
    private EstadoSolicitud estadoSolicitud;
    private String observaciones;
    private int cantidadSolicitada;
    private Long idProveedor;
}
