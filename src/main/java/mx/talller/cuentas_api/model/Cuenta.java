package mx.talller.cuentas_api.model;
import java.math.BigDecimal;
import mx.talller.cuentas_api.exception.SaldoInsuficienteException;
import lombok.Getter;

/**
 *cuenta
 */

@Getter 
public class Cuenta {
private Long id;    
private String numero;
private String nombre;
private BigDecimal saldo;

public Cuenta(String numero, String nombre, BigDecimal monto) {
    this.numero = numero;
    this.nombre = nombre;
    this.saldo = monto;
}

public void cargar(BigDecimal monto) {
    if (saldo.compareTo(monto) < 0) {
        throw new SaldoInsuficienteException("Saldo Insuficiente");
    }
    saldo = saldo.subtract(monto);
    
}
}