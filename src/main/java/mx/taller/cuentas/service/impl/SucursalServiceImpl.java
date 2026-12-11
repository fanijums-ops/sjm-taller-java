package mx.taller.cuentas.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import mx.taller.cuentas.exception.ClaveDuplicadaException;
import mx.taller.cuentas.exception.SucursalNoEncontradaException;
import mx.taller.cuentas.model.Sucursal;
import mx.taller.cuentas.repository.SucursalRepository;
import mx.taller.cuentas.service.SucursalService;

@Service
public class SucursalServiceImpl implements SucursalService {

    private final SucursalRepository sucursalRepository;

    public SucursalServiceImpl(SucursalRepository sucursalRepository) {
        this.sucursalRepository = sucursalRepository;
    }

    @Override
    public List<Sucursal> listar() {
        return sucursalRepository.findAll();
    }

    @Override
    public Sucursal buscarPorId(Long id) {
        return sucursalRepository.findById(id)
                .orElseThrow(() -> new SucursalNoEncontradaException(id));
    }

    @Override
    public Sucursal crear(String clave, String nombre, String ciudad) {

        if (sucursalRepository.findByClave(clave).isPresent()) {
            throw new ClaveDuplicadaException(clave);
        }

        Sucursal sucursal = new Sucursal(clave, nombre, ciudad);

        return sucursalRepository.save(sucursal);
    }

    @Override
    public Sucursal actualizar(Long id, String nombre, String ciudad) {

        Sucursal sucursal = buscarPorId(id);

        sucursal.actualizar(nombre, ciudad);

        return sucursalRepository.save(sucursal);
    }

    @Override
    public void eliminar(Long id) {

        buscarPorId(id);

        sucursalRepository.deleteById(id);
    }
}