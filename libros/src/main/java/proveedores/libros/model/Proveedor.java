package proveedores.libros.model;
import java.sql.Date;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "Proveedor")
public class Proveedor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Column(nullable=false)
    private String nombre;

    @NotBlank(message = "EL Rut es obligatorio")
    @Column(nullable=false)
    private String rut;

    @NotBlank(message = "La dirección es obligatoria")
    @Column(nullable=false)
    private String direccion;

    @NotBlank(message = "El teléfono es obligatorio")
    @Column(nullable=false)
    private String telefono;

    @NotBlank(message = "El email es obligatorio")

    @Column(nullable = false)
    private String email;

    @Column(nullable=true)
    private Date fechaRegistro;

    @Column(nullable = false)
    private Boolean activo = true;
    
    @OneToMany(mappedBy = "proveedor", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<Solicitud> solicitudes;
} 
