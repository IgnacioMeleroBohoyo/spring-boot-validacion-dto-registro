package es.ignacio.validacion;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/registros")
public class RegistroController {

    // Almacén en memoria: el objetivo de la práctica es la validación, no la persistencia.
    private final Map<String, RegistroRequest> porEmail = new ConcurrentHashMap<>();

    @PostMapping
    public ResponseEntity<Map<String, String>> registrar(@Valid @RequestBody RegistroRequest request) {
        String email = request.email().toLowerCase();
        if (porEmail.putIfAbsent(email, request) != null) {
            throw new EmailDuplicadoException(email);
        }
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("nombre", request.nombre(), "email", email, "dni", request.dni()));
    }

    @GetMapping
    public List<Map<String, String>> listar() {
        return porEmail.values().stream()
                .map(r -> Map.of("nombre", r.nombre(), "email", r.email().toLowerCase()))
                .toList();
    }
}
