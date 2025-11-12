/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author MI COMPU
 */


import java.io.*;
import java.util.ArrayList;

public class GestionarUsuarios {

    private final String rutaArchivo;
    private ArrayList<Usuario> usuarios;

    public GestionarUsuarios(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
        this.usuarios = leerArchivo();
    }

    public GestionarUsuarios() {
        this("data/usuarios.txt");
    }

    public void agregarUsuario(Usuario u) {
        usuarios.add(u);
        guardarArchivo();
    }

    public ArrayList<Usuario> listarUsuarios() {
        return new ArrayList<>(usuarios);
    }

    public Usuario buscarPorCorreoYClave(String correo, String clave) {
        for (Usuario u : usuarios) {
            if (u.getCorreo().equalsIgnoreCase(correo)
                    && u.getContrasena().equals(clave)) {
                return u;
            }
        }
        return null;
    }

    public Usuario buscarPorId(String id) {
        for (Usuario u : usuarios) {
            if (u.getId().equals(id)) {
                return u;
            }
        }
        return null;
    }

    public void eliminarUsuario(String id) {
        usuarios.removeIf(u -> u.getId().equals(id));
        guardarArchivo();
    }

    public void actualizarUsuario(Usuario nuevo) {
        for (Usuario u : usuarios) {
            if (u.getId().equals(nuevo.getId())) {
                u.setNombre(nuevo.getNombre());
                u.setEdad(nuevo.getEdad());
                u.setCorreo(nuevo.getCorreo());
                u.setTipo(nuevo.getTipo());
                u.setDireccion(nuevo.getDireccion());
                u.setContrasena(nuevo.getContrasena());
                break;
            }
        }
        guardarArchivo();
    }

    private void guardarArchivo() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(rutaArchivo, false))) {

            for (Usuario u : usuarios) {
                bw.write(String.join(",",
                        u.getId(),
                        u.getNombre(),
                        String.valueOf(u.getEdad()),
                        u.getCorreo(),
                        u.getTipo(),
                        u.getDireccion(),
                        u.getContrasena()));
                bw.newLine();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private ArrayList<Usuario> leerArchivo() {
        ArrayList<Usuario> lista = new ArrayList<>();
        File archivo = new File(rutaArchivo);

        if (!archivo.exists()) {
            return lista;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;

            while ((linea = br.readLine()) != null) {
                String[] c = linea.split(",");
                if (c.length == 7) {
                    lista.add(new Usuario(
                            c[0], c[1], Integer.parseInt(c[2]),
                            c[3], c[4], c[5], c[6]
                    ));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return lista;
    }
}