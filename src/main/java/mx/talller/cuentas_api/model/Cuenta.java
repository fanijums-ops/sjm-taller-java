package mx.talller.cuentas_api.model;
import java.math.BigDecimal;
import mx.talller.cuentas_api.exception.SaldoInsuficienteException;
import lombok.Getter;
import mx.talller.cuentas_api.exception.DatoInvalidoException;
import mx.talller.cuentas_api.exception.ReglaNegocioException;
import mx.talller.cuentas_api.exception.MontoInvalidoException;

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
    if(nombre==null ){
        throw new DatoInvalidoException("El titular no puede ser nulo");
    }
     if(nombre.equals("  ")){
        throw new ReglaNegocioException("El nombre del titular no puede estar vacio");
    }
    if(monto.compareTo(BigDecimal.ZERO) < 0){
        throw new MontoInvalidoException("El monto no puede ser negativo");
    }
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

public void abonar(BigDecimal monto) {
    this.saldo = this.saldo.add(monto);
}


}