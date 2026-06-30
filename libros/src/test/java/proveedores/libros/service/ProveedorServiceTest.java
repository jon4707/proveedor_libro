package proveedores.libros.service;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.BDDMockito.*;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import proveedores.libros.dto.ProveedorDTO;
import proveedores.libros.model.Proveedor;
import proveedores.libros.repository.ProveedorRepository;

@ExtendWith(MockitoExtension.class)
class ProveedorServiceTest {

    @Mock
    private ProveedorRepository proveedorRepository;

    @InjectMocks
    private ProveedorService proveedorService;

    @Test
    void crear_deberiaGuardarYRetornarDTO() {
        ProveedorDTO dto = new ProveedorDTO(null, "Proveedor A", "12.345.678-9",
                "Calle 1", "987654321", "correo@test.cl", null, true, null);
        Proveedor proveedorGuardado = new Proveedor(1L, "Proveedor A", "12.345.678-9",
                "Calle 1", "987654321", "correo@test.cl", new Date(), true, null);
        given(proveedorRepository.save(any(Proveedor.class))).willReturn(proveedorGuardado);

        ProveedorDTO resultado = proveedorService.crear(dto);

        assertThat(resultado).isNotNull();
        assertThat(resultado.getId()).isEqualTo(1L);
        assertThat(resultado.getNombre()).isEqualTo("Proveedor A");
        assertThat(resultado.getActivo()).isTrue();
        assertThat(resultado.getFechaRegistro()).isNotNull();
    }

    @Test
    void buscarPorId_cuandoExiste_deberiaRetornarDTO() {
        Proveedor proveedor = new Proveedor(1L, "Proveedor A", "12.345.678-9",
                "Calle 1", "987654321", "correo@test.cl", new Date(), true, null);
        given(proveedorRepository.findById(1L)).willReturn(Optional.of(proveedor));

        ProveedorDTO resultado = proveedorService.buscarPorId(1L);

        assertThat(resultado).isNotNull();
        assertThat(resultado.getId()).isEqualTo(1L);
    }

    @Test
    void buscarPorId_cuandoNoExiste_deberiaRetornarNull() {
        given(proveedorRepository.findById(99L)).willReturn(Optional.empty());

        ProveedorDTO resultado = proveedorService.buscarPorId(99L);

        assertThat(resultado).isNull();
    }

    @Test
    void listar_deberiaRetornarLista() {
        Proveedor p1 = new Proveedor(1L, "A", "1", "C1", "111", "a@c", new Date(), true, null);
        Proveedor p2 = new Proveedor(2L, "B", "2", "C2", "222", "b@c", new Date(), true, null);
        given(proveedorRepository.findAll()).willReturn(List.of(p1, p2));

        List<ProveedorDTO> resultado = proveedorService.listar();

        assertThat(resultado).hasSize(2);
    }

    @Test
    void modificar_deberiaActualizarYRetornarDTO() {
        Proveedor existente = new Proveedor(1L, "Viejo", "1", "C1", "111", "a@c", new Date(), true, null);
        ProveedorDTO dto = new ProveedorDTO(null, "Nuevo", "2", "C2", "222", "b@c", null, false, null);
        given(proveedorRepository.findById(1L)).willReturn(Optional.of(existente));
        given(proveedorRepository.save(any(Proveedor.class))).willAnswer(invocation -> invocation.getArgument(0));

        ProveedorDTO resultado = proveedorService.modificar(1L, dto);

        assertThat(resultado.getNombre()).isEqualTo("Nuevo");
        assertThat(resultado.getRut()).isEqualTo("2");
        assertThat(resultado.getActivo()).isFalse();
    }

    @Test
    void modificar_cuandoNoExiste_deberiaLanzarExcepcion() {
        given(proveedorRepository.findById(99L)).willReturn(Optional.empty());

        assertThatThrownBy(() -> proveedorService.modificar(99L, new ProveedorDTO()))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("No existe el proveedor");
    }

    @Test
    void eliminar_deberiaEliminar() {
        willDoNothing().given(proveedorRepository).deleteById(1L);

        proveedorService.eliminar(1L);

        then(proveedorRepository).should().deleteById(1L);
    }
}
