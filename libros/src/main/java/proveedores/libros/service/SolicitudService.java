package proveedores.libros.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import proveedores.libros.dto.SolicitudDTO;
import proveedores.libros.model.EstadoSolicitud;
import proveedores.libros.model.Proveedor;
import proveedores.libros.model.Solicitud;
import proveedores.libros.repository.ProveedorRepository;
import proveedores.libros.repository.SolicitudRepository;

@Service
@Transactional
public class SolicitudService {
    @Autowired
    private SolicitudRepository solicitudRepository;

    @Autowired
    private ProveedorRepository proveedorRepository;

    private SolicitudDTO toDTO(Solicitud s) {
        return new SolicitudDTO(
            s.getId(), s.getIdSucursal(), s.getFechaSolicitud(),
            s.getEstadoSolicitud(), s.getObservaciones(),
            s.getCantidadSolicitada(), s.getProveedor().getId()
        );
    }

    public SolicitudDTO crear(SolicitudDTO dto) {
        Proveedor proveedor = proveedorRepository.findById(dto.getIdProveedor())
                .orElseThrow(() -> new RuntimeException("Proveedor no encontrado"));
        Solicitud solicitud = new Solicitud();
        solicitud.setIdSucursal(dto.getIdSucursal());
        solicitud.setFechaSolicitud(dto.getFechaSolicitud());
        solicitud.setEstadoSolicitud(dto.getEstadoSolicitud());
        solicitud.setObservaciones(dto.getObservaciones());
        solicitud.setCantidadSolicitada(dto.getCantidadSolicitada());
        solicitud.setProveedor(proveedor);
        return toDTO(solicitudRepository.save(solicitud));
    }

    public List<SolicitudDTO> listar() {
        return solicitudRepository.findAll().stream()
                .map(this::toDTO).collect(Collectors.toList());
    }

    public List<SolicitudDTO> listarPorProveedor(Long idProveedor) {
        return solicitudRepository.findByProveedorId(idProveedor).stream()
                .map(this::toDTO).collect(Collectors.toList());
    }

    public SolicitudDTO buscarPorId(Long id) {
        return solicitudRepository.findById(id).map(this::toDTO).orElse(null);
    }

    public SolicitudDTO modificar(Long id, SolicitudDTO dto) {
        Solicitud existente = solicitudRepository.findById(id).orElse(null);
        if (existente == null) return null;
        Proveedor proveedor = proveedorRepository.findById(dto.getIdProveedor())
                .orElseThrow(() -> new RuntimeException("Proveedor no encontrado"));
        existente.setIdSucursal(dto.getIdSucursal());
        existente.setFechaSolicitud(dto.getFechaSolicitud());
        existente.setEstadoSolicitud(dto.getEstadoSolicitud());
        existente.setObservaciones(dto.getObservaciones());
        existente.setCantidadSolicitada(dto.getCantidadSolicitada());
        existente.setProveedor(proveedor);
        return toDTO(solicitudRepository.save(existente));
    }

    public SolicitudDTO actualizarEstado(Long id, EstadoSolicitud estado) {
        Solicitud existente = solicitudRepository.findById(id).orElse(null);
        if (existente == null) return null;
        existente.setEstadoSolicitud(estado);
        return toDTO(solicitudRepository.save(existente));
    }

    public void eliminar(Long id) {
        solicitudRepository.deleteById(id);
    }
}
