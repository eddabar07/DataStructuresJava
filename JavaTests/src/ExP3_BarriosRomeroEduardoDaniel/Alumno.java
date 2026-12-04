package ExP3_BarriosRomeroEduardoDaniel;

import java.util.Arrays;

public class Alumno {
    // Declaracion de variables
    private String nombre;
    private int edad;
    private int[] calSemestrales;
    private double promSemestral;

    // Constructor
    public Alumno(String nombre, int edad, int[] calSemestrales, double promSemestral){
        this.nombre = nombre;
        this.edad = edad;
        this.calSemestrales = calSemestrales;
        this.promSemestral = promSemestral;
    }

    public Alumno(){}

    // Getters and Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public int[] getCalSemestrales() {
        return calSemestrales;
    }

    public void setCalSemestrales(int[] calSemestrales) {
        this.calSemestrales = calSemestrales;
    }

    public double getPromSemestral() {
        return promSemestral;
    }

    public void setPromSemestral(double promSemestral) {
        this.promSemestral = promSemestral;
    }

    // toString
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append("Alumno: ").append(nombre).append("\n");
        sb.append("Edad: ").append(edad).append("\n");
        sb.append("Calificaciones Semestrales: ").append(Arrays.toString(calSemestrales)).append("\n");
        sb.append("Promedio Semestral: ").append(promSemestral);
        System.out.println();

        return sb.toString();
    }    
}