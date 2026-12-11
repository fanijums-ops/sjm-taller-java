package mx.taller.cuentas.exception;

public class ClaveDuplicadaException
        extends ReglaNegocioException {

    public ClaveDuplicadaException(String clave) {
        super("Ya existe una sucursal con la clave: " + clave);
    }
}