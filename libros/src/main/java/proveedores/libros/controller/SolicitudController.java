package proveedores.libros.controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import proveedores.libros.model.EstadoSolicitud;
import proveedores.libros.model.Solicitud;
import proveedores.libros.service.SolicitudService;

@RestController
@RequestMapping("api/v1/solicitudes")
public class SolicitudController {
    @Autowired
    private SolicitudService solicitudService;
 
    @PostMapping
    public Solicitud crear(@RequestBody Solicitud solicitud) {
        return solicitudService.crear(solicitud);
    }
 
   
    @GetMapping
    public List<Solicitud> listar() {
        return solicitudService.listar();
    }
 
    
    @GetMapping("/proveedor/{idProveedor}")
    public List<Solicitud> listarPorProveedor(@PathVariable Long idProveedor) {
        return solicitudService.listarPorProveedor(idProveedor);
    }
 
    @GetMapping("/{id}")
    public ResponseEntity<Solicitud> buscarPorId(@PathVariable Long id) {
        Solicitud solicitud = solicitudService.buscarPorId(id);
        if (solicitud == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(solicitud);
    }
 
    @PutMapping("/{id}")
    public ResponseEntity<Solicitud> modificar(@PathVariable Long id, @RequestBody Solicitud solicitud) {
        Solicitud actualizada = solicitudService.modificar(id, solicitud);
        if (actualizada == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(actualizada);
    }
 
    
    @PatchMapping("/{id}/estado")
    public ResponseEntity<Solicitud> actualizarEstado(@PathVariable Long id, @RequestParam EstadoSolicitud estado) {
        Solicitud actualizada = solicitudService.actualizarEstado(id, estado);
        if (actualizada == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(actualizada);
    }
 
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        solicitudService.eliminar(id);
    }
}