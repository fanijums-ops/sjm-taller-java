package mx.taller.cuentas.service.impl;

import java.util.List;

import mx.taller.cuentas.model.Sucursal;
import mx.taller.cuentas.repository.SucursalRepository;
import mx.taller.cuentas.service.SucursalService;

public class SucursalServiceImpl implements SucursalService {

    private final SucursalRepository sucursalRepository;

    public SucursalServiceImpl(SucursalRepository sucursalRepository) {
        this.sucursalRepository = sucursalRepository;
    }

    @Override
    public List<Sucursal> listar() {
        throw new UnsupportedOperationException();
    }

    @Override
    public Sucursal buscarPorId(Long id) {
        throw new UnsupportedOperationException();
    }

    @Override
    public Sucursal crear(String clave, String nombre, String ciudad) {
        throw new UnsupportedOperationException();
    }

    @Override
    public Sucursal actualizar(Long id, String nombre, String ciudad) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void eliminar(Long id) {
        throw new UnsupportedOperationException();
    }
}