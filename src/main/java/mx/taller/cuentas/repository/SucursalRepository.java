package mx.taller.cuentas.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import mx.taller.cuentas.model.Sucursal;

public interface SucursalRepository extends JpaRepository<Sucursal, Long> {

    Optional<Sucursal> findByClave(String clave);

}