package Fist_Hibernet;

import javax.persistence.*;

/**
 * Clase entidad que representa la tabla 'rol' de la base de datos.
 */
@Entity
@Table(name="rol")
public class Rol {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_rol")
    private int idRol;

    @Column(name="Nombre_rol")
    private String nombreRol;

    // Getters y setters con comentarios descriptivos

    public int getIdRol() {
        return idRol;
    }

    public void setIdRol(int idRol) {
        this.idRol = idRol;
    }

    public String getNombreRol() {
        return nombreRol;
    }

    public void setNombreRol(String nombreRol) {
        this.nombreRol = nombreRol;
    }
}

