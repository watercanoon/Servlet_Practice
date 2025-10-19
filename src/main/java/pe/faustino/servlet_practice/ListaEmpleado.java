package pe.faustino.servlet_practice;

public class ListaEmpleado {

    private Nodo cabeza;

    public void agregar(Empleado e) {
        Nodo nuevo = new Nodo(e);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo aux = cabeza;
            while (aux.siguiente != null) {
                aux = aux.siguiente;
            }
            aux.siguiente = nuevo;
        }
    }

    public boolean eliminar(String codigo) {
        if (cabeza == null) {
            return false;
        }

        if (cabeza.empleado.getCodigo().equals(codigo)) {
            cabeza = cabeza.siguiente;
            return true;
        }

        Nodo aux = cabeza;
        while (aux.siguiente != null) {
            if (aux.siguiente.empleado.getCodigo().equals(codigo)) {
                aux.siguiente = aux.siguiente.siguiente;
                return true;
            }
            aux = aux.siguiente;
        }
        return false;
    }

    public String mostrar() {
        if (cabeza == null) {
            return "<p>No hay empleados registrados.</p>";
        }

        StringBuilder sb = new StringBuilder("<table border='1'><tr><th>Código</th><th>Nombre</th><th>Fecha Nacimiento</th><th>Edad</th></tr>");
        Nodo aux = cabeza;
        while (aux != null) {
            Empleado e = aux.empleado;
            sb.append("<tr>")
                    .append("<td>").append(e.getCodigo()).append("</td>")
                    .append("<td>").append(e.getNombre()).append("</td>")
                    .append("<td>").append(e.getFechaNaci()).append("</td>")
                    .append("<td>").append(e.getEdad()).append("</td>")
                    .append("</tr>");
            aux = aux.siguiente;
        }
        sb.append("</table>");
        return sb.toString();
    }
}
