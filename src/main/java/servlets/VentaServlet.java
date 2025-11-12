/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package servlets;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;
import java.time.LocalDate;
import modelo.*;

@WebServlet("/VentaServlet")
public class VentaServlet extends HttpServlet {

    private GestionarUsuarios gestorUsuarios;
    private GestionarMedicamentos gestorMedicamentos;
    private String rutaReporte;

    @Override
    public void init() throws ServletException {

        String rutaBase = getServletContext().getRealPath("/data");
        new File(rutaBase).mkdirs();

        gestorUsuarios = new GestionarUsuarios(rutaBase + "/usuarios.txt");
        gestorMedicamentos = new GestionarMedicamentos(rutaBase + "/medicamentos.txt");

        rutaReporte = rutaBase + "/reporte.txt";
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        reenviar(request, response, null);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");

        if ("registrar".equals(accion)) {
            registrarVenta(request, response);
        } else {
            reenviar(request, response, null);
        }
    }

    private void registrarVenta(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Usuario usuarioSesion = (Usuario) request.getSession().getAttribute("usuario");

        String idUsuario = (usuarioSesion != null)
                ? usuarioSesion.getId()
                : request.getParameter("idUsuario");

        String codigoMedicamento = request.getParameter("codigoMedicamento");
        int cantidad = Integer.parseInt(request.getParameter("cantidad"));

        Usuario usuario = gestorUsuarios.buscarPorId(idUsuario);
        Medicamento medicamento = gestorMedicamentos.buscarPorCodigo(codigoMedicamento);

        if (usuario == null) {
            reenviar(request, response, "Usuario no encontrado.");
            return;
        }

        if (medicamento == null) {
            reenviar(request, response, "Medicamento no encontrado.");
            return;
        }

        double total = medicamento.getPrecio() * cantidad;

        try (PrintWriter pw = new PrintWriter(new FileWriter(rutaReporte, true))) {
            pw.println("Fecha: " + LocalDate.now());
            pw.println("Usuario: " + usuario.getNombre() + " (" + usuario.getCorreo() + ")");
            pw.println("Medicamento: " + medicamento.getNombre());
            pw.println("Cantidad: " + cantidad);
            pw.println("Precio unitario: " + medicamento.getPrecio());
            pw.println("Total: " + total);
            pw.println("--------------------------------------------------------");
        }

        reenviar(request, response, "Reporte generado correctamente");
    }

    private void reenviar(HttpServletRequest request, HttpServletResponse response, String mensaje)
            throws ServletException, IOException {

        request.setAttribute("usuarios", gestorUsuarios.listarUsuarios());
        request.setAttribute("medicamentos", gestorMedicamentos.listarMedicamentos());

        if (mensaje != null) {
            request.setAttribute("mensaje", mensaje);
        }

        request.getRequestDispatcher("venta.jsp").forward(request, response);
    }
}
