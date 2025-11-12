/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package servlets;
import jakarta.servlet.*;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.ArrayList;
import modelo.Usuario;
import modelo.GestionarUsuarios;

@WebServlet("/ServletUsuarios")
@MultipartConfig
public class UsuarioServlet extends HttpServlet {

    private GestionarUsuarios gestor;

    @Override
    public void init() throws ServletException {
        String ruta = getServletContext().getRealPath("/data/usuarios.txt");
        gestor = new GestionarUsuarios(ruta);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");

        if ("listar".equals(accion)) {
            mostrarLista(request, response);
        } else {
            response.sendRedirect("login.jsp");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");

        if (accion == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        switch (accion) {
            case "login":
                login(request, response);
                break;

            case "registrar":
                registrar(request, response);
                break;

            case "eliminar":
                eliminar(request, response);
                break;

            case "editar":
                editar(request, response);
                break;

            case "actualizar":
                actualizar(request, response);
                break;

            default:
                response.sendRedirect("login.jsp");
                break;
        }
    }

    private void login(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String correo = request.getParameter("correo");
        String contrasena = request.getParameter("contrasena");

        Usuario u = gestor.buscarPorCorreoYClave(correo, contrasena);

        if (u != null) {
            request.getSession().setAttribute("usuario", u);
            response.sendRedirect("index.jsp");
        } else {
            request.setAttribute("error", "Credenciales incorrectas");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }

    private void registrar(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        Usuario u = new Usuario(
                request.getParameter("id"),
                request.getParameter("nombre"),
                Integer.parseInt(request.getParameter("edad")),
                request.getParameter("correo"),
                request.getParameter("tipo"),
                request.getParameter("direccion"),
                request.getParameter("contrasena")
        );

        gestor.agregarUsuario(u);
        response.sendRedirect("ServletUsuarios?accion=listar");
    }

    private void eliminar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        gestor.eliminarUsuario(request.getParameter("id"));
        mostrarLista(request, response);
    }

    private void editar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String id = request.getParameter("id");
        Usuario encontrado = gestor.buscarPorId(id);
        request.setAttribute("usuario", encontrado);
        request.getRequestDispatcher("editarUsuario.jsp").forward(request, response);
    }

    private void actualizar(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        Usuario u = new Usuario(
                request.getParameter("id"),
                request.getParameter("nombre"),
                Integer.parseInt(request.getParameter("edad")),
                request.getParameter("correo"),
                request.getParameter("tipo"),
                request.getParameter("direccion"),
                request.getParameter("contrasena")
        );
        gestor.actualizarUsuario(u);
        response.sendRedirect("ServletUsuarios?accion=listar");
    }

    private void mostrarLista(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        ArrayList<Usuario> lista = gestor.listarUsuarios();
        request.setAttribute("usuarios", lista);
        request.getRequestDispatcher("listUsers.jsp").forward(request, response);
    }
}
