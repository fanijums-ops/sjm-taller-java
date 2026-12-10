package mx.taller.cuentas.repository;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;

import mx.taller.cuentas.model.Cuenta;
import mx.taller.cuentas.enums.EstatusCuenta;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DataJpaTest
public class CuentaRepositoryTest {

    private final CuentaRepository cuentaRepository;
    private final TestEntityManager entityManager;

    @Autowired
    public CuentaRepositoryTest(
            CuentaRepository cuentaRepository,
            TestEntityManager entityManager) {

        this.cuentaRepository = cuentaRepository;
        this.entityManager = entityManager;
    }

    // Prueba 1: Guardar
    @Test
    void guardarAsignaId() {

        Cuenta cuenta = cuentaRepository.save(
                new Cuenta("1000000001", "Ana López",
                        new BigDecimal("100.00")));

        assertNotNull(cuenta.getId());
    }

    // Prueba 2: Buscar por ID
    @Test
    void buscarPorIdRecuperaCuenta() {

        Cuenta guardada = cuentaRepository.save(
                new Cuenta("1000000001", "Ana López",
                        new BigDecimal("100.00")));

        Long id = guardada.getId();

        entityManager.flush();
        entityManager.clear();

        Cuenta encontrada = cuentaRepository.findById(id)
                .orElseThrow();

        assertEquals("1000000001", encontrada.getNumero());
        assertEquals("Ana López", encontrada.getTitular());
        assertEquals(0, new BigDecimal("100.00")
                .compareTo(encontrada.getSaldo()));
        assertEquals(EstatusCuenta.ACTIVA, encontrada.getEstatus());
        
        }
            // Prueba 3: Buscar por número
    @Test
    void buscarPorNumero() {

        cuentaRepository.save(
                new Cuenta("1000000001", "Ana López",
                        new BigDecimal("100.00")));

        entityManager.flush();
        entityManager.clear();

        assertTrue(cuentaRepository
                .findByNumero("1000000001").isPresent());

        assertTrue(cuentaRepository
                .findByNumero("9999999999").isEmpty());
    }
        // Prueba 4: Eliminar
    @Test
    void eliminarCuenta() {

        Cuenta guardada = cuentaRepository.save(
                new Cuenta("1000000001", "Ana López",
                        new BigDecimal("100.00")));

        Long id = guardada.getId();

        entityManager.flush();
        entityManager.clear();

        assertTrue(cuentaRepository.findById(id).isPresent());

        cuentaRepository.deleteById(id);

        entityManager.flush();
        entityManager.clear();

        assertTrue(cuentaRepository.findById(id).isEmpty());
    }
}