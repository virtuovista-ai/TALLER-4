package com.mycompany.producto;

import java.util.ArrayList;

public class GestionInventario {
    private final ArrayList<Producto> listaProductos = new ArrayList<>();

    // CREATE: Registro de productos
    public void registrarProducto(Producto p) {
        if (buscarPorCodigo(p.getCodigo()) == null) {
            listaProductos.add(p);
            System.out.println("Producto registrado con éxito.");
        } else {
            System.out.println("Error: El código ya existe.");
        }
    }

    // READ: Consulta por código
    public Producto buscarPorCodigo(String codigo) {
        for (Producto p : listaProductos) {
            if (p.getCodigo().equalsIgnoreCase(codigo)) {
                return p;
            }
        }
        return null;
    }

    // UPDATE: Actualización de todos los campos excepto código
    public void actualizarProducto(String codigo, String nombre, String desc, double pBase, double pVenta, String cat, int cant) {
        Producto p = buscarPorCodigo(codigo);
        if (p != null && p.isActivo()) {
            p.setNombre(nombre);
            p.setDescripcion(desc);
            p.setPrecioBase(pBase);
            p.setPrecioVenta(pVenta);
            p.setCategoria(cat);
            p.setCantidad(cant);
            System.out.println("Producto actualizado correctamente.");
        } else {
            System.out.println("Producto no encontrado o inactivo.");
        }
    }

    // DELETE: Eliminación lógica
    public void eliminarLogico(String codigo) {
        Producto p = buscarPorCodigo(codigo);
        if (p != null) {
            p.setActivo(false);
            System.out.println("Producto marcado como inactivo (eliminado lógicamente).");
        } else {
            System.out.println("Producto no encontrado.");
        }
    }
}