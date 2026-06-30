package proveedores.libros.service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import proveedores.libros.dto.ProveedorDTO;
import proveedores.libros.dto.SolicitudDTO;
import proveedores.libros.model.Proveedor;
import proveedores.libros.model.Solicitud;
import proveedores.libros.repository.ProveedorRepository;

@Service
@Transactional
public class ProveedorService {
    @Autowired
    private ProveedorRepository proveedorRepository;

    private SolicitudDTO toSolicitudDTO(Solicitud s) {
        return new SolicitudDTO(
            s.getId(), s.getIdSucursal(), s.getFechaSolicitud(),
            s.getEstadoSolicitud(), s.getObservaciones(),
            s.getCantidadSolicitada(), s.getProveedor().getId()
        );
    }

    private ProveedorDTO toDTO(Proveedor p) {
        List<SolicitudDTO> solicitudes = p.getSolicitudes() != null ?
                p.getSolicitudes().stream().map(this::toSolicitudDTO).collect(Collectors.toList()) :
                null;
        return new ProveedorDTO(
            p.getId(), p.getNombre(), p.getRut(), p.getDireccion(),
            p.getTelefono(), p.getEmail(), p.getFechaRegistro(),
            p.getActivo(), solicitudes
        );
    }

    private Proveedor toEntity(ProveedorDTO dto) {
        Proveedor p = new Proveedor();
        p.setNombre(dto.getNombre());
        p.setRut(dto.getRut());
        p.setDireccion(dto.getDireccion());
        p.setTelefono(dto.getTelefono());
        p.setEmail(dto.getEmail());
        p.setFechaRegistro(dto.getFechaRegistro());
        p.setActivo(dto.getActivo());
        return p;
    }

    public ProveedorDTO crear(ProveedorDTO dto) {
        Proveedor proveedor = toEntity(dto);
        proveedor.setFechaRegistro(new Date());
        proveedor.setActivo(true);
        return toDTO(proveedorRepository.save(proveedor));
    }

    public ProveedorDTO buscarPorId(Long id) {
        return proveedorRepository.findById(id).map(this::toDTO).orElse(null);
    }

    public List<ProveedorDTO> listar() {
        return proveedorRepository.findAll().stream()
                .map(this::toDTO).collect(Collectors.toList());
    }

    public ProveedorDTO modificar(Long id, ProveedorDTO dto) {
        Proveedor existente = proveedorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No existe el proveedor"));
        existente.setNombre(dto.getNombre());
        existente.setRut(dto.getRut());
        existente.setDireccion(dto.getDireccion());
        existente.setTelefono(dto.getTelefono());
        existente.setEmail(dto.getEmail());
        existente.setActivo(dto.getActivo());
        return toDTO(proveedorRepository.save(existente));
    }

    public void eliminar(Long id) {
        proveedorRepository.deleteById(id);
    }
}
