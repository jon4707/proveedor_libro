package proveedores.libros.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import proveedores.libros.model.Solicitud;

public interface SolicitudRepository extends JpaRepository<Solicitud,Long>{
    @Query("SELECT s FROM Solicitud s WHERE s.proveedor.id = :idProveedor")
    List<Solicitud> findByProveedorId(@Param("idProveedor") Long idProveedor);
}
