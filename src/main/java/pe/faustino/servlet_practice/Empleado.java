package pe.faustino.servlet_practice;

import java.time.LocalDate;
import java.time.Period;

public class Empleado {

    private String codigo;
    private String nombre;
    private LocalDate fechaNaci;
    private int edad;

    public Empleado(String codigo, String nombre, LocalDate fechaNaci) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.fechaNaci = fechaNaci;
        this.edad = calcularEdad(fechaNaci);
    }

    private int calcularEdad(LocalDate fechaNaci) {
        return Period.between(fechaNaci, LocalDate.now()).getYears();
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public LocalDate getFechaNaci() {
        return fechaNaci;
    }

    public int getEdad() {
        return edad;
    }
}
