package mx.taller.cuentas.exception;

public class SucursalNoEncontradaException
        extends RecursoNoEncontradoException {

    public SucursalNoEncontradaException(Long id) {
        super("Sucursal no encontrada con id: " + id);
    }
}