package mx.talller.cuentas_api.model;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;


import java.math.BigDecimal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import mx.talller.cuentas_api.exception.DatoInvalidoException;
import mx.talller.cuentas_api.exception.ReglaNegocioException;
import mx.talller.cuentas_api.exception.SaldoInsuficienteException;
import mx.talller.cuentas_api.exception.MontoInvalidoException;


public class CuentaTest {
    private Cuenta cuenta;

    @BeforeEach 
    public void setUp() {
        cuenta = new Cuenta("10000000", "Stephanie Juarez", new BigDecimal("100.00"));
    }

    @Test 
    @DisplayName("Ciclo 1: guarda el número y nace sin id")
    public void crearCreada() {
     assertAll(
            () -> assertEquals("10000000", cuenta.getNumero()),
            () -> assertEquals("Stephanie Juarez", cuenta.getNombre()),
            () -> assertEquals(new BigDecimal("100.00"), cuenta.getSaldo()),
            () -> assertNull(cuenta.getId())
     );
    }
     

    @Test                   
    @DisplayName("Ciclo 2: Titular vacio o nulo")
    public void titularVacioNulo() {
        assertThrows(ReglaNegocioException.class, () -> new Cuenta("10000000", "  ", new BigDecimal("100.00")));
        assertThrows(DatoInvalidoException.class, () -> new Cuenta("10000000", null, new BigDecimal("100.00")));
    }

    @Test
    @DisplayName("Ciclo 3: Saldo inicial negativo")
    public void deberiaLanzarExcepcionCuandoElSaldoInicialEsNegativo() {
    assertThrows(MontoInvalidoException.class, () ->
        new Cuenta("1234567890", "Ana García",
                   new BigDecimal("-100.00"))
    );
}
    @Test 
    @DisplayName("Ciclo 4: Saldo igual a 150")

    public void deberiaIncrementarElSaldoAlAbonar() {

    // Arrange
    Cuenta cuenta = new Cuenta(
        "1234567890",
        "Ana García",
        new BigDecimal("100.00")
    );

    // Act

    cuenta.abonar(new BigDecimal("50.00"));

    // Assert
    
    assertEquals(new BigDecimal("150.00"), cuenta.getSaldo());
}

    
    @Test 
    @DisplayName("Ciclo 8 R3: Saldo insuficiente")
    public void cargarMasQueElSaldoInsuficiente() {
        assertThrows(SaldoInsuficienteException.class, () -> cuenta.cargar(new BigDecimal("100.01")));
        assertEquals(0, cuenta.getSaldo().compareTo(new BigDecimal("100.00")));
    }

}