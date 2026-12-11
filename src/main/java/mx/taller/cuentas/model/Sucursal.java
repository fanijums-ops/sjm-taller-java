package mx.taller.cuentas.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;

import lombok.Getter;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@Getter
@Entity
@Table(name = "sucursales")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Sucursal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String clave;

    private String nombre;

    private String ciudad;

    public Sucursal(String clave, String nombre, String ciudad) {
        this.clave = clave;
        this.nombre = nombre;
        this.ciudad = ciudad;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void actualizar(String nombre, String ciudad) {
        this.nombre = nombre;
        this.ciudad = ciudad;
    }
}
