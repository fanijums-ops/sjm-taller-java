package mx.taller.cuentas.service;

import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import mx.taller.cuentas.repository.SucursalRepository;
import mx.taller.cuentas.service.impl.SucursalServiceImpl;

import java.util.Optional;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

import mx.taller.cuentas.model.Sucursal;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.never;

import mx.taller.cuentas.exception.ClaveDuplicadaException;
import mx.taller.cuentas.exception.SucursalNoEncontradaException;

@ExtendWith(MockitoExtension.class)
class SucursalServiceImplTest {

    @Mock
    private SucursalRepository sucursalRepository;

    @InjectMocks
    private SucursalServiceImpl sucursalService;

        // Prueba 1: Crear correctamente
    @Test
    void crearSucursalCorrectamente() {

        Sucursal sucursal = new Sucursal(
                "SUC-001", "Sucursal Centro", "Ciudad de México");

        sucursal.setId(1L);

        when(sucursalRepository.findByClave("SUC-001"))
                .thenReturn(Optional.empty());

        when(sucursalRepository.save(any(Sucursal.class)))
                .thenReturn(sucursal);

        Sucursal resultado = sucursalService.crear(
                "SUC-001", "Sucursal Centro", "Ciudad de México");

        assertSame(sucursal, resultado);

        verify(sucursalRepository).findByClave("SUC-001");
        verify(sucursalRepository).save(any(Sucursal.class));
    }
        // Prueba 2: Crear con clave repetida
    @Test
    void crearSucursalConClaveRepetida() {

        Sucursal existente = new Sucursal(
                "SUC-001", "Sucursal Centro", "Ciudad de México");

        when(sucursalRepository.findByClave("SUC-001"))
                .thenReturn(Optional.of(existente));

        assertThrows(ClaveDuplicadaException.class,
                () -> sucursalService.crear(
                        "SUC-001", "Sucursal Norte", "Monterrey"));

        verify(sucursalRepository, never())
                .save(any(Sucursal.class));
    }
        // Prueba 3: Buscar por ID correcto
    @Test
    void buscarPorIdCorrectamente() {

        Sucursal sucursal = new Sucursal(
                "SUC-001", "Sucursal Centro", "Ciudad de México");

        sucursal.setId(1L);

        when(sucursalRepository.findById(1L))
                .thenReturn(Optional.of(sucursal));

        Sucursal resultado = sucursalService.buscarPorId(1L);

        assertSame(sucursal, resultado);

        verify(sucursalRepository).findById(1L);
    }
        // Prueba 4: Buscar por ID no encontrado
    @Test
    void buscarPorIdNoEncontrado() {

        when(sucursalRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(SucursalNoEncontradaException.class,
                () -> sucursalService.buscarPorId(99L));

        verify(sucursalRepository).findById(99L);
    }
}