package bbdd_mariadb;

import java.util.Date;

public class Estudiante {

    private int nia;
    private String nombre;
    private Date fecha_de_nacimiento;

    public Estudiante(int nia, String nombre, Date fecha_de_nacimiento) {

        this.nia = nia;
        this.nombre = nombre;
        this.fecha_de_nacimiento = fecha_de_nacimiento;
    }

    public int getNia() {
        return nia;
    }

    public String getNombre() {
        return nombre;
    }

    public Date getFecha_de_nacimiento() {
        return fecha_de_nacimiento;
    }

    @Override

    public String toString() {

        return "[NIA = " + nia + ", nombre = " + nombre + ", fecha de nacimiento = " + fecha_de_nacimiento + "]";
    }
}
