package mx.taller.cuentas.exception;

public class CuentaConSaldoException extends ReglaNegocioException {

    public CuentaConSaldoException(Long id) {
        super("No existe la cuenta con id " + id);
    }

}
