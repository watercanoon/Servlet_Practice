package servlet;


import pe.faustino.servlet_practice.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;

import javax.servlet.http.*;

@WebServlet(name = "EmpleadoServlet", urlPatterns = {"/EmpleadoServlet"})
public class EmpleadoServlet extends HttpServlet {

    private ListaEmpleado lista = new ListaEmpleado();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        String accion = request.getParameter("accion");

        if ("Registrar".equals(accion)) {
            String codigo = request.getParameter("codigo");
            String nombre = request.getParameter("nombre");
            LocalDate fecha = LocalDate.parse(request.getParameter("fecha"));
            Empleado e = new Empleado(codigo, nombre, fecha);
            lista.agregar(e);
            out.println("<h3>Empleado registrado correctamente</h3>");
        } else if ("Eliminar".equals(accion)) {
            String codigo = request.getParameter("codigo");
            boolean ok = lista.eliminar(codigo);
            out.println(ok ? "<h3>Empleado eliminado</h3>" : "<h3>No se encontró el empleado</h3>");
        }

        out.println("<h2>Lista Actual de Empleados:</h2>");
        out.println(lista.mostrar());
        out.println("<a href='index.html'>Volver</a>");
    }
}
