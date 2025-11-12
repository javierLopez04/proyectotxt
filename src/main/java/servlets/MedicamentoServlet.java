/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package servlets;

/**
 *
 * @author MI COMPU
 */
import jakarta.servlet.RequestDispatcher; 
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.LinkedList;
import modelo.GestionarMedicamentos;
import modelo.Medicamento;

@WebServlet("/medicamentos")
public class MedicamentoServlet extends HttpServlet {

    GestionarMedicamentos gestor = new GestionarMedicamentos();
     @Override
    public void init() throws ServletException {
        String ruta = getServletContext().getRealPath("/data/medicamentos.txt");
        gestor = new GestionarMedicamentos(ruta);
    }


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("registrar".equals(action)) {
            registrarMedicamento(request, response);
        } else if ("eliminar".equals(action)) {
            eliminarMedicamento(request, response);
        } else if ("eliminarVencidos".equals(action)) {
            gestor.eliminarVencidos();
            mostrarLista(request, response);
        } else if ("listar".equals(action)) {
            mostrarLista(request, response);
        } else if ("buscar".equals(action)) {
            buscarMedicamento(request, response);
        } else if ("editar".equals(action)) {
            editarMedicamento(request, response);
        } else if ("actualizar".equals(action)) {
            actualizarMedicamento(request, response);
        }
    }

    void registrarMedicamento(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String codigo = request.getParameter("codigo");
        String nombre = request.getParameter("nombre");
        String tipo = request.getParameter("tipo");
        int cantidad = Integer.parseInt(request.getParameter("cantidad"));
        String fecha = request.getParameter("fechaVencimiento");
        double precio = Double.parseDouble(request.getParameter("precio"));

        Medicamento nuevo = new Medicamento(codigo, nombre, tipo, cantidad, fecha, precio);
        gestor.agregarMedicamento(nuevo);

        mostrarLista(request, response);
    }

    void eliminarMedicamento(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String codigo = request.getParameter("codigo");
        gestor.eliminarMedicamento(codigo);
        mostrarLista(request, response);
    }

    void editarMedicamento(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String codigo = request.getParameter("codigo");
        Medicamento seleccionado = null;

        for (Medicamento m : gestor.listarMedicamentos()) {
            if (m.getCodigo().equals(codigo)) {
                seleccionado = m;
                break;
            }
        }

        request.setAttribute("medicamento", seleccionado);
        RequestDispatcher rd = request.getRequestDispatcher("editarMedicamento.jsp");
        rd.forward(request, response);
    }

    
    void actualizarMedicamento(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String codigo = request.getParameter("codigo");
        String nombre = request.getParameter("nombre");
        String tipo = request.getParameter("tipo");
        int cantidad = Integer.parseInt(request.getParameter("cantidad"));
        String fecha = request.getParameter("fechaVencimiento");
        double precio = Double.parseDouble(request.getParameter("precio"));

        Medicamento nuevo = new Medicamento(codigo, nombre, tipo, cantidad, fecha, precio);
        gestor.actualizarMedicamento(nuevo);

        mostrarLista(request, response);
    }

    
    void mostrarLista(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("medicamentos", gestor.listarMedicamentos());
        RequestDispatcher rd = request.getRequestDispatcher("listar.jsp");
        rd.forward(request, response);
    }

    
    void buscarMedicamento(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String codigoBuscado = request.getParameter("codigo");
        LinkedList<Medicamento> resultado = new LinkedList<>();

        for (Medicamento m : gestor.listarMedicamentos()) {
            if (m.getCodigo().equalsIgnoreCase(codigoBuscado)
                    || m.getNombre().toLowerCase().contains(codigoBuscado.toLowerCase())) {
                resultado.add(m);
            }
        }

        if (resultado.isEmpty()) {
            request.setAttribute("medicamentos", new LinkedList<>());
        } else {
            request.setAttribute("medicamentos", resultado);
        }

        RequestDispatcher rd = request.getRequestDispatcher("listar.jsp");
        rd.forward(request, response);
    }
}