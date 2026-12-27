package es.ignacio.validacion;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/** Anotación propia: comprueba el formato y la letra de control de un DNI español. */
@Documented
@Constraint(validatedBy = DniValidador.class)
@Target({ElementType.FIELD, ElementType.RECORD_COMPONENT, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface DniValido {
    String message() default "el DNI no es válido (formato o letra de control)";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
