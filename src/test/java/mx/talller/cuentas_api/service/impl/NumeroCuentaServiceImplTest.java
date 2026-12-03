package mx.talller.cuentas_api.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class NumeroCuentaServiceImplTest {
    private NumeroCuentaServiceImpl numeroCuentaService;
    
    @BeforeEach //creacion de objeto antes de cada prueba
    void setUp() {
        numeroCuentaService = new NumeroCuentaServiceImpl();
    }

@Test
    void testSiguiente() {
        String numeroCuenta = numeroCuentaService.siguiente();

        assertTrue(numeroCuenta.matches("\\d{10}"));
    }
@Test 

    void dosLlamadasDevuelvenNumerosDistintosYConsecutivos() {
        String primero = numeroCuentaService.siguiente();
        String segundo = numeroCuentaService.siguiente();

        assertNotEquals(primero, segundo);
        assertEquals(
            Long.parseLong(primero) + 1,
            Long.parseLong(segundo)
        );

}
}
