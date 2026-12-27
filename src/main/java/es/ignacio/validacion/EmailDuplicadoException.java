package es.ignacio.validacion;

public class EmailDuplicadoException extends RuntimeException {
    public EmailDuplicadoException(String email) {
        super("ya existe un registro con el email " + email);
    }
}
