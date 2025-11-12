/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author MI COMPU
 */


public class Usuario {

    private String id;
    private String nombre;
    private int edad;
    private String correo;
    private String tipo;
    private String direccion;
    private String contrasena;

    public Usuario(String id, String nombre, int edad, String correo, String tipo, String direccion, String contrasena) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.correo = correo;
        this.tipo = tipo;
        this.direccion = direccion;
        this.contrasena = contrasena;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }
    public String getCorreo() { return correo; }
    public String getTipo() { return tipo; }
    public String getDireccion() { return direccion; }
    public String getContrasena() { return contrasena; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setEdad(int edad) { this.edad = edad; }
    public void setCorreo(String correo) { this.correo = correo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }
}