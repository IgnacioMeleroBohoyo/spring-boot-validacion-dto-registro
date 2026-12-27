package es.ignacio.validacion;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class RegistroControllerTest {

    @Autowired
    MockMvc mockMvc;

    private String json(String email, String dni, String contrasena, String repetir) {
        return """
                {"nombre":"Ana García","email":"%s","dni":"%s","telefono":"612345678",
                 "fechaNacimiento":"2000-05-17","contrasena":"%s","repetirContrasena":"%s"}
                """.formatted(email, dni, contrasena, repetir);
    }

    @Test
    void registroValidoDevuelve201() throws Exception {
        mockMvc.perform(post("/api/registros").contentType(MediaType.APPLICATION_JSON)
                        .content(json("ana@ejemplo.es", "12345678Z", "secreto123", "secreto123")))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.email").value("ana@ejemplo.es"));
    }

    @Test
    void dniConLetraIncorrectaDevuelve400ConElCampo() throws Exception {
        mockMvc.perform(post("/api/registros").contentType(MediaType.APPLICATION_JSON)
                        .content(json("ana@ejemplo.es", "12345678A", "secreto123", "secreto123")))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.campos.dni").exists());
    }

    @Test
    void contrasenasDistintasDevuelve400EnRepetirContrasena() throws Exception {
        mockMvc.perform(post("/api/registros").contentType(MediaType.APPLICATION_JSON)
                        .content(json("ana@ejemplo.es", "12345678Z", "secreto123", "otra12345")))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.campos.repetirContrasena").exists());
    }

    @Test
    void emailRepetidoDevuelve409() throws Exception {
        String cuerpo = json("ana@ejemplo.es", "12345678Z", "secreto123", "secreto123");
        mockMvc.perform(post("/api/registros").contentType(MediaType.APPLICATION_JSON).content(cuerpo))
                .andExpect(status().isCreated());
        mockMvc.perform(post("/api/registros").contentType(MediaType.APPLICATION_JSON).content(cuerpo))
                .andExpect(status().isConflict());
    }
}
