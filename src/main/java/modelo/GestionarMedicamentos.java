/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author MI COMPU
 */
import java.util.LinkedList;
import java.time.LocalDate;

public class GestionarMedicamentos {

    private LinkedList<Medicamento> lista = new LinkedList<>();

    public void agregarMedicamento(Medicamento m) {
        lista.add(m);
    }

    public LinkedList<Medicamento> listarMedicamentos() {
        return lista;
    }

    public void eliminarMedicamento(String codigo) {
        lista.removeIf(m -> m.getCodigo().equals(codigo));
    }

    public void eliminarVencidos() {
        lista.removeIf(m -> {
            LocalDate hoy = LocalDate.now();
            return LocalDate.parse(m.getFechaVencimiento()).isBefore(hoy);
        });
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
    }

    public LinkedList<Medicamento> buscarPorCodigoONombre(String filtro) {
        LinkedList<Medicamento> resultados = new LinkedList<>();

        for (Medicamento m : lista) {

            if (m.getCodigo().equalsIgnoreCase(filtro) || m.getNombre().toLowerCase().contains(filtro.toLowerCase())) {
                resultados.add(m);
            }
        }
        return resultados;
    }
}
