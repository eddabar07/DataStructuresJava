package ExP3_BarriosRomeroEduardoDaniel;

public class AnalisisDeDatos {
     // Mostrar informacion de todos los alumnos
    public void mostrarInformacion(Nodo raiz) {

        if (raiz != null) {
            // Recorrer arbol I-R-D (Orden)
            mostrarInformacion(raiz.getnodoIzquierdo());
            System.out.println(raiz.getAlumno());
            mostrarInformacion(raiz.getNodoDerecho());
        }
    }

    // Mostrar alumnos por promedio
    public boolean mostrarPorPromedio(Nodo raiz, double promedio) {

        if (raiz == null) {
            return false;
        }

        boolean encontrado = false;

        // Buscar en lado izquierdo
        if (mostrarPorPromedio(raiz.getnodoIzquierdo(), promedio)) {
            encontrado = true;
        }

        // Obtener promedio del alumno
        double promedioAlumno = raiz.getAlumno().getPromSemestral();

        // Comparar promedios
        if (Math.abs(promedioAlumno - promedio) < 0.01) {

            System.out.println(raiz.getAlumno());
            encontrado = true;
        }

        // Buscar en lado derecho
        if (mostrarPorPromedio(raiz.getNodoDerecho(), promedio)) {
            encontrado = true;
        }

        return encontrado;
    }
    // Mostrar alumnos por rango de promedio
    public boolean mostrarPorRango(Nodo raiz, double minimo, double maximo) {

        if (raiz == null) {
            return false;
        }

        boolean encontrado = false;

        // Recorrido I-R-D (Orden)
        if (mostrarPorRango(raiz.getnodoIzquierdo(), minimo, maximo)) {
            encontrado = true;
        }

        double promedio = raiz.getAlumno().getPromSemestral();

        // Validar si el promedio esta dentro del rango
        if (promedio >= minimo && promedio <= maximo) {

            System.out.println(raiz.getAlumno());
            encontrado = true;
        }

        if (mostrarPorRango(raiz.getNodoDerecho(), minimo, maximo)) {
            encontrado = true;
        }

        return encontrado;
    }
}
