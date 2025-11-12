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
import java.time.LocalDate;
import java.util.LinkedList;

public class GestionarMedicamentos {

    private LinkedList<Medicamento> lista = new LinkedList<>();
    private final String rutaArchivo;

    public GestionarMedicamentos(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
        leerDesdeArchivo();
    }

    public GestionarMedicamentos() {
        this("data/medicamentos.txt");
    }

    public void agregarMedicamento(Medicamento m) {
        lista.add(m);
        guardarEnArchivo();
    }

    public LinkedList<Medicamento> listarMedicamentos() {
        return lista;
    }

    public void eliminarMedicamento(String codigo) {
        lista.removeIf(m -> m.getCodigo().equals(codigo));
        guardarEnArchivo();
    }

    public void eliminarVencidos() {
        lista.removeIf(m -> {
            LocalDate hoy = LocalDate.now();
            return LocalDate.parse(m.getFechaVencimiento()).isBefore(hoy);
        });
        guardarEnArchivo();
    }

    public void actualizarMedicamento(Medicamento nuevo) {
        for (Medicamento m : lista) {
            if (m.getCodigo().equals(nuevo.getCodigo())) {
                m.setNombre(nuevo.getNombre());
                m.setTipo(nuevo.getTipo());
                m.setCantidad(nuevo.getCantidad());
                m.setFechaVencimiento(nuevo.getFechaVencimiento());
                m.setPrecio(nuevo.getPrecio());
                break;
            }
        }
        guardarEnArchivo();
    }

    public LinkedList<Medicamento> buscarPorCodigoONombre(String filtro) {
        LinkedList<Medicamento> resultados = new LinkedList<>();
        for (Medicamento m : lista) {
            if (m.getCodigo().equalsIgnoreCase(filtro)
                    || m.getNombre().toLowerCase().contains(filtro.toLowerCase())) {
                resultados.add(m);
            }
        }
        return resultados;
    }

    public Medicamento buscarPorCodigo(String codigoMedicamento) {
        for (Medicamento m : lista) {
            if (m.getCodigo().equalsIgnoreCase(codigoMedicamento)) {
                return m;
            }
        }
        return null;
    }

    private void guardarEnArchivo() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(rutaArchivo, false))) {
            for (Medicamento m : lista) {
                pw.println(m.getCodigo() + ";" + m.getNombre() + ";" + m.getTipo() + ";"
                        + m.getCantidad() + ";" + m.getFechaVencimiento() + ";" + m.getPrecio());
            }
        } catch (IOException e) {
            System.out.println("Error al guardar archivo: " + e.getMessage());
        }
    }

    private void leerDesdeArchivo() {
        File archivo = new File(rutaArchivo);
        if (!archivo.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(";");
                if (datos.length == 6) {
                    lista.add(new Medicamento(
                            datos[0], datos[1], datos[2],
                            Integer.parseInt(datos[3]),
                            datos[4], Double.parseDouble(datos[5])
                    ));
                }
            }
        } catch (IOException e) {
            System.out.println("Error al leer archivo: " + e.getMessage());
        }
    }
}
