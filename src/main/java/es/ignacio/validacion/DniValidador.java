package es.ignacio.validacion;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class DniValidador implements ConstraintValidator<DniValido, String> {

    private static final String LETRAS = "TRWAGMYFPDXBNJZSQVHLCKE";

    @Override
    public boolean isValid(String dni, ConstraintValidatorContext context) {
        if (dni == null || dni.isBlank()) {
            return true; // de eso se encarga @NotBlank
        }
        String limpio = dni.trim().toUpperCase();
        if (!limpio.matches("\\d{8}[A-Z]")) {
            return false;
        }
        int numero = Integer.parseInt(limpio.substring(0, 8));
        return limpio.charAt(8) == LETRAS.charAt(numero % 23);
    }
}
