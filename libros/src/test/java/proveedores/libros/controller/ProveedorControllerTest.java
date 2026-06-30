package proveedores.libros.controller;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.BDDMockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.Date;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;

import proveedores.libros.dto.ProveedorDTO;
import proveedores.libros.service.ProveedorService;

@WebMvcTest(ProveedorController.class)
class ProveedorControllerTest {

    @Autowired
    private MockMvc mockMvc;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @MockitoBean
    private ProveedorService proveedorService;

    private ProveedorDTO crearDTO(Long id) {
        return new ProveedorDTO(id, "Proveedor " + id, "12.345.678-" + id,
                "Calle " + id, "98765432" + id, "correo" + id + "@test.cl",
                new Date(), true, null);
    }

    @Test
    void crear_deberiaRetornar200() throws Exception {
        ProveedorDTO dto = crearDTO(1L);
        given(proveedorService.crear(any(ProveedorDTO.class))).willReturn(dto);

        mockMvc.perform(post("/api/v1/proveedor")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L));
    }

    @Test
    void crear_cuandoError_deberiaRetornar400() throws Exception {
        given(proveedorService.crear(any(ProveedorDTO.class)))
                .willThrow(new RuntimeException("Error"));

        mockMvc.perform(post("/api/v1/proveedor")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new ProveedorDTO())))
                .andExpect(status().isBadRequest());
    }

    @Test
    void listar_deberiaRetornar200() throws Exception {
        given(proveedorService.listar()).willReturn(List.of(crearDTO(1L), crearDTO(2L)));

        mockMvc.perform(get("/api/v1/proveedor"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    void buscarPorId_deberiaRetornar200() throws Exception {
        given(proveedorService.buscarPorId(1L)).willReturn(crearDTO(1L));

        mockMvc.perform(get("/api/v1/proveedor/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L));
    }

    @Test
    void buscarPorId_cuandoNoExiste_deberiaRetornar404() throws Exception {
        given(proveedorService.buscarPorId(99L)).willReturn(null);

        mockMvc.perform(get("/api/v1/proveedor/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void modificar_deberiaRetornar200() throws Exception {
        ProveedorDTO dto = crearDTO(1L);
        given(proveedorService.modificar(anyLong(), any(ProveedorDTO.class))).willReturn(dto);

        mockMvc.perform(put("/api/v1/proveedor/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L));
    }

    @Test
    void modificar_cuandoNoExiste_deberiaRetornar404() throws Exception {
        given(proveedorService.modificar(anyLong(), any(ProveedorDTO.class)))
                .willThrow(new RuntimeException("No existe el proveedor"));

        mockMvc.perform(put("/api/v1/proveedor/99")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new ProveedorDTO())))
                .andExpect(status().isNotFound());
    }

    @Test
    void eliminar_deberiaRetornar204() throws Exception {
        willDoNothing().given(proveedorService).eliminar(1L);

        mockMvc.perform(delete("/api/v1/proveedor/1"))
                .andExpect(status().isNoContent());
    }
}
