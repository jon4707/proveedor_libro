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

import jakarta.validation.Valid;
import proveedores.libros.dto.SolicitudDTO;
import proveedores.libros.model.EstadoSolicitud;
import proveedores.libros.service.SolicitudService;

@RestController
@RequestMapping("api/v1/solicitudes")
public class SolicitudController {
    @Autowired
    private SolicitudService solicitudService;

    @PostMapping
    public ResponseEntity<?> crear(@Valid @RequestBody SolicitudDTO dto) {
        try {
            return ResponseEntity.ok(solicitudService.crear(dto));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping
    public List<SolicitudDTO> listar() {
        return solicitudService.listar();
    }

    @GetMapping("/proveedor/{idProveedor}")
    public List<SolicitudDTO> listarPorProveedor(@PathVariable Long idProveedor) {
        return solicitudService.listarPorProveedor(idProveedor);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SolicitudDTO> buscarPorId(@PathVariable Long id) {
        SolicitudDTO dto = solicitudService.buscarPorId(id);
        if (dto == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(dto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SolicitudDTO> modificar(@PathVariable Long id, @Valid @RequestBody SolicitudDTO dto) {
        SolicitudDTO actualizada = solicitudService.modificar(id, dto);
        if (actualizada == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(actualizada);
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<SolicitudDTO> actualizarEstado(@PathVariable Long id, @RequestParam EstadoSolicitud estado) {
        SolicitudDTO actualizada = solicitudService.actualizarEstado(id, estado);
        if (actualizada == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(actualizada);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        solicitudService.eliminar(id);
    }
}
