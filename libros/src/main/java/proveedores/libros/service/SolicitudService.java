package proveedores.libros.service;

import proveedores.libros.model.EstadoSolicitud;
import proveedores.libros.model.Solicitud;
import proveedores.libros.repository.SolicitudRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.util.List;


@Service
@Transactional
public class SolicitudService {
    @Autowired
    private SolicitudRepository solicitudRepository;
 
    
    public Solicitud crear(Solicitud solicitud){
        return solicitudRepository.save(solicitud);
    }
 
    public List<Solicitud> listar() {
        return solicitudRepository.findAll();
    }
 
    
    public List<Solicitud> listarPorProveedor(Long idProveedor) {
        return solicitudRepository.findByProveedorId(idProveedor);
    }
 
    public Solicitud buscarPorId(Long id) {
        return solicitudRepository.findById(id).orElse(null);
    }
 
    public Solicitud modificar(Long id, Solicitud solicitud) {
        Solicitud existente = solicitudRepository.findById(id).orElse(null);
        if (existente == null) return null;
 
        existente.setIdSucursal(solicitud.getIdSucursal());
        existente.setFechaSolicitud(solicitud.getFechaSolicitud());
        existente.setEstadoSolicitud(solicitud.getEstadoSolicitud());
        existente.setObservaciones(solicitud.getObservaciones());
        existente.setCantidadSolicitada(solicitud.getCantidadSolicitada());
        existente.setProveedor(solicitud.getProveedor());
 
        return solicitudRepository.save(existente);
    }
 
    
    public Solicitud actualizarEstado(Long id, EstadoSolicitud estado) {
        Solicitud existente = solicitudRepository.findById(id).orElse(null);
        if (existente == null) return null;
        existente.setEstadoSolicitud(estado);
        return solicitudRepository.save(existente);
    }
 
    public void eliminar(Long id) {
        solicitudRepository.deleteById(id);
    }
}
