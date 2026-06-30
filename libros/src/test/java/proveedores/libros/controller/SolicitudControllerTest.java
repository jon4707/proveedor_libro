package proveedores.libros.controller;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.BDDMockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;

import proveedores.libros.dto.SolicitudDTO;
import proveedores.libros.model.EstadoSolicitud;
import proveedores.libros.service.SolicitudService;

@WebMvcTest(SolicitudController.class)
class SolicitudControllerTest {

    @Autowired
    private MockMvc mockMvc;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @MockitoBean
    private SolicitudService solicitudService;

    private SolicitudDTO crearDTO(Long id) {
        return new SolicitudDTO(id, 1L, Date.valueOf(LocalDate.now()),
                EstadoSolicitud.pendiente, "obs", 10, 1L);
    }

    @Test
    void crear_deberiaRetornar200() throws Exception {
        SolicitudDTO dto = crearDTO(1L);
        given(solicitudService.crear(any(SolicitudDTO.class))).willReturn(dto);

        mockMvc.perform(post("/api/v1/solicitudes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L));
    }

    @Test
    void crear_cuandoError_deberiaRetornar400() throws Exception {
        given(solicitudService.crear(any(SolicitudDTO.class)))
                .willThrow(new RuntimeException("Proveedor no encontrado"));

        mockMvc.perform(post("/api/v1/solicitudes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new SolicitudDTO())))
                .andExpect(status().isBadRequest());
    }

    @Test
    void listar_deberiaRetornar200() throws Exception {
        given(solicitudService.listar()).willReturn(List.of(crearDTO(1L), crearDTO(2L)));

        mockMvc.perform(get("/api/v1/solicitudes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    void listarPorProveedor_deberiaRetornar200() throws Exception {
        given(solicitudService.listarPorProveedor(1L)).willReturn(List.of(crearDTO(1L)));

        mockMvc.perform(get("/api/v1/solicitudes/proveedor/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1));
    }

    @Test
    void buscarPorId_deberiaRetornar200() throws Exception {
        given(solicitudService.buscarPorId(1L)).willReturn(crearDTO(1L));

        mockMvc.perform(get("/api/v1/solicitudes/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L));
    }

    @Test
    void buscarPorId_cuandoNoExiste_deberiaRetornar404() throws Exception {
        given(solicitudService.buscarPorId(99L)).willReturn(null);

        mockMvc.perform(get("/api/v1/solicitudes/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void modificar_deberiaRetornar200() throws Exception {
        SolicitudDTO dto = crearDTO(1L);
        given(solicitudService.modificar(anyLong(), any(SolicitudDTO.class))).willReturn(dto);

        mockMvc.perform(put("/api/v1/solicitudes/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L));
    }

    @Test
    void modificar_cuandoNoExiste_deberiaRetornar404() throws Exception {
        given(solicitudService.modificar(anyLong(), any(SolicitudDTO.class))).willReturn(null);

        mockMvc.perform(put("/api/v1/solicitudes/99")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new SolicitudDTO())))
                .andExpect(status().isNotFound());
    }

    @Test
    void actualizarEstado_deberiaRetornar200() throws Exception {
        SolicitudDTO dto = crearDTO(1L);
        dto.setEstadoSolicitud(EstadoSolicitud.aceptada);
        given(solicitudService.actualizarEstado(anyLong(), any(EstadoSolicitud.class))).willReturn(dto);

        mockMvc.perform(patch("/api/v1/solicitudes/1/estado")
                        .param("estado", "aceptada"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L));
    }

    @Test
    void actualizarEstado_cuandoNoExiste_deberiaRetornar404() throws Exception {
        given(solicitudService.actualizarEstado(anyLong(), any(EstadoSolicitud.class))).willReturn(null);

        mockMvc.perform(patch("/api/v1/solicitudes/99/estado")
                        .param("estado", "aceptada"))
                .andExpect(status().isNotFound());
    }

    @Test
    void eliminar_deberiaRetornar200() throws Exception {
        willDoNothing().given(solicitudService).eliminar(1L);

        mockMvc.perform(delete("/api/v1/solicitudes/1"))
                .andExpect(status().isOk());
    }
}
