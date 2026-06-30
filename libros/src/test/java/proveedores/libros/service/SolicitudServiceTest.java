package proveedores.libros.service;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.BDDMockito.*;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import proveedores.libros.dto.SolicitudDTO;
import proveedores.libros.model.EstadoSolicitud;
import proveedores.libros.model.Proveedor;
import proveedores.libros.model.Solicitud;
import proveedores.libros.repository.ProveedorRepository;
import proveedores.libros.repository.SolicitudRepository;

@ExtendWith(MockitoExtension.class)
class SolicitudServiceTest {

    @Mock
    private SolicitudRepository solicitudRepository;

    @Mock
    private ProveedorRepository proveedorRepository;

    @InjectMocks
    private SolicitudService solicitudService;

    private Proveedor crearProveedor() {
        return new Proveedor(1L, "Proveedor A", "12.345.678-9",
                "Calle 1", "987654321", "correo@test.cl", new java.util.Date(), true, null);
    }

    @Test
    void crear_deberiaGuardarYRetornarDTO() {
        Proveedor proveedor = crearProveedor();
        SolicitudDTO dto = new SolicitudDTO(null, 1L, Date.valueOf(LocalDate.now()),
                EstadoSolicitud.pendiente, "obs", 10, 1L);
        Solicitud solicitudGuardada = new Solicitud(1L, 1L, Date.valueOf(LocalDate.now()),
                EstadoSolicitud.pendiente, "obs", 10, proveedor);

        given(proveedorRepository.findById(1L)).willReturn(Optional.of(proveedor));
        given(solicitudRepository.save(any(Solicitud.class))).willReturn(solicitudGuardada);

        SolicitudDTO resultado = solicitudService.crear(dto);

        assertThat(resultado).isNotNull();
        assertThat(resultado.getId()).isEqualTo(1L);
        assertThat(resultado.getEstadoSolicitud()).isEqualTo(EstadoSolicitud.pendiente);
    }

    @Test
    void crear_cuandoProveedorNoExiste_deberiaLanzarExcepcion() {
        SolicitudDTO dto = new SolicitudDTO(null, 1L, Date.valueOf(LocalDate.now()),
                EstadoSolicitud.pendiente, "obs", 10, 99L);
        given(proveedorRepository.findById(99L)).willReturn(Optional.empty());

        assertThatThrownBy(() -> solicitudService.crear(dto))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("Proveedor no encontrado");
    }

    @Test
    void listar_deberiaRetornarLista() {
        Proveedor proveedor = crearProveedor();
        Solicitud s1 = new Solicitud(1L, 1L, Date.valueOf(LocalDate.now()),
                EstadoSolicitud.pendiente, "obs1", 10, proveedor);
        Solicitud s2 = new Solicitud(2L, 2L, Date.valueOf(LocalDate.now()),
                EstadoSolicitud.enviada, "obs2", 20, proveedor);
        given(solicitudRepository.findAll()).willReturn(List.of(s1, s2));

        List<SolicitudDTO> resultado = solicitudService.listar();

        assertThat(resultado).hasSize(2);
    }

    @Test
    void listarPorProveedor_deberiaRetornarLista() {
        Proveedor proveedor = crearProveedor();
        Solicitud s1 = new Solicitud(1L, 1L, Date.valueOf(LocalDate.now()),
                EstadoSolicitud.pendiente, "obs", 10, proveedor);
        given(solicitudRepository.findByProveedorId(1L)).willReturn(List.of(s1));

        List<SolicitudDTO> resultado = solicitudService.listarPorProveedor(1L);

        assertThat(resultado).hasSize(1);
    }

    @Test
    void buscarPorId_deberiaRetornarDTO() {
        Proveedor proveedor = crearProveedor();
        Solicitud solicitud = new Solicitud(1L, 1L, Date.valueOf(LocalDate.now()),
                EstadoSolicitud.pendiente, "obs", 10, proveedor);
        given(solicitudRepository.findById(1L)).willReturn(Optional.of(solicitud));

        SolicitudDTO resultado = solicitudService.buscarPorId(1L);

        assertThat(resultado).isNotNull();
        assertThat(resultado.getId()).isEqualTo(1L);
    }

    @Test
    void buscarPorId_cuandoNoExiste_deberiaRetornarNull() {
        given(solicitudRepository.findById(99L)).willReturn(Optional.empty());

        SolicitudDTO resultado = solicitudService.buscarPorId(99L);

        assertThat(resultado).isNull();
    }

    @Test
    void modificar_deberiaActualizarYRetornarDTO() {
        Proveedor proveedor = crearProveedor();
        Solicitud existente = new Solicitud(1L, 1L, Date.valueOf(LocalDate.now()),
                EstadoSolicitud.pendiente, "vieja", 5, proveedor);
        SolicitudDTO dto = new SolicitudDTO(null, 2L, Date.valueOf(LocalDate.of(2026, 7, 1)),
                EstadoSolicitud.enviada, "nueva", 10, 1L);

        given(solicitudRepository.findById(1L)).willReturn(Optional.of(existente));
        given(proveedorRepository.findById(1L)).willReturn(Optional.of(proveedor));
        given(solicitudRepository.save(any(Solicitud.class))).willAnswer(invocation -> invocation.getArgument(0));

        SolicitudDTO resultado = solicitudService.modificar(1L, dto);

        assertThat(resultado).isNotNull();
        assertThat(resultado.getIdSucursal()).isEqualTo(2L);
        assertThat(resultado.getEstadoSolicitud()).isEqualTo(EstadoSolicitud.enviada);
        assertThat(resultado.getCantidadSolicitada()).isEqualTo(10);
    }

    @Test
    void modificar_cuandoNoExiste_deberiaRetornarNull() {
        given(solicitudRepository.findById(99L)).willReturn(Optional.empty());

        SolicitudDTO resultado = solicitudService.modificar(99L, new SolicitudDTO());

        assertThat(resultado).isNull();
    }

    @Test
    void actualizarEstado_deberiaCambiarEstado() {
        Proveedor proveedor = crearProveedor();
        Solicitud existente = new Solicitud(1L, 1L, Date.valueOf(LocalDate.now()),
                EstadoSolicitud.pendiente, "obs", 10, proveedor);
        given(solicitudRepository.findById(1L)).willReturn(Optional.of(existente));
        given(solicitudRepository.save(any(Solicitud.class))).willAnswer(invocation -> invocation.getArgument(0));

        SolicitudDTO resultado = solicitudService.actualizarEstado(1L, EstadoSolicitud.aceptada);

        assertThat(resultado.getEstadoSolicitud()).isEqualTo(EstadoSolicitud.aceptada);
    }

    @Test
    void actualizarEstado_cuandoNoExiste_deberiaRetornarNull() {
        given(solicitudRepository.findById(99L)).willReturn(Optional.empty());

        SolicitudDTO resultado = solicitudService.actualizarEstado(99L, EstadoSolicitud.aceptada);

        assertThat(resultado).isNull();
    }

    @Test
    void eliminar_deberiaEliminar() {
        willDoNothing().given(solicitudRepository).deleteById(1L);

        solicitudService.eliminar(1L);

        then(solicitudRepository).should().deleteById(1L);
    }
}
