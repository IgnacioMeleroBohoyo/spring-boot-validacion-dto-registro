package es.ignacio.validacion;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.util.Objects;

public class ContrasenasCoincidenValidador
        implements ConstraintValidator<ContrasenasCoinciden, RegistroRequest> {

    @Override
    public boolean isValid(RegistroRequest request, ConstraintValidatorContext context) {
        if (request == null) {
            return true;
        }
        boolean coinciden = Objects.equals(request.contrasena(), request.repetirContrasena());
        if (!coinciden) {
            // Asociamos el error al campo repetirContrasena para que el cliente
            // pueda mostrarlo junto a ese input y no como error genérico.
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(context.getDefaultConstraintMessageTemplate())
                    .addPropertyNode("repetirContrasena")
                    .addConstraintViolation();
        }
        return coinciden;
    }
}
