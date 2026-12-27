# Validación avanzada de DTOs con Spring Boot

Proyecto de práctica (aprendizaje) de un registro de usuarios centrado en
**validar bien la entrada** antes de que llegue a la lógica de negocio.

## Qué consolida

En proyectos anteriores ya usé validación básica (`@NotBlank`, `@Email`) y un
manejo global de errores. Aquí doy un paso más dentro del mismo tema:

- **Validador personalizado de campo**: `@DniValido` comprueba el formato del
  DNI español y su letra de control (módulo 23).
- **Validación a nivel de clase**: `@ContrasenasCoinciden` compara dos campos
  del DTO y asocia el error a `repetirContrasena` para que el cliente pueda
  mostrarlo junto a ese input.
- **Respuesta de error útil**: un `@RestControllerAdvice` devuelve un mapa
  `campo -> mensaje` con código 400, y 409 si el email ya está registrado.

## Tecnologías

- Java 21, Spring Boot 3.3 (Web + Validation), Maven
- Tests con JUnit 5 y MockMvc

## Cómo ejecutarlo

```bash
mvn spring-boot:run
```

Ejemplo de registro válido:

```bash
curl -X POST http://localhost:8080/api/registros \
  -H "Content-Type: application/json" \
  -d '{"nombre":"Ana García","email":"ana@ejemplo.es","dni":"12345678Z",
       "telefono":"612345678","fechaNacimiento":"2000-05-17",
       "contrasena":"secreto123","repetirContrasena":"secreto123"}'
```

Si cambias la letra del DNI o las contraseñas no coinciden, la respuesta es un
400 con el campo concreto que falla. Los registros se guardan en memoria: el
objetivo de la práctica es la validación, no la persistencia.

## Tests

```bash
mvn test
```

Cubren el registro válido (201), DNI con letra incorrecta (400 con el campo),
contraseñas distintas (400) y email repetido (409).
