package com.mycompany.producto;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GestionInventario inventario = new GestionInventario();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- KD-ELECTRONICS SYSTEM ---");
            System.out.println("1. Registrar Producto");
            System.out.println("2. Consultar por Código");
            System.out.println("3. Actualizar Producto");
            System.out.println("4. Eliminar Producto (Lógico)");
            System.out.println("5. Salir");
            opcion = sc.nextInt();
            sc.nextLine(); // Limpiar buffer

            switch (opcion) {
                case 1:
                    System.out.print("Código: "); String cod = sc.nextLine();
                    System.out.print("Nombre: "); String nom = sc.nextLine();
                    System.out.print("Precio Venta: "); double pv = sc.nextDouble();
                    inventario.registrarProducto(new Producto(cod, nom, "Electrónico", 100, pv, "General", 10));
                    break;
                case 2:
                    System.out.print("Ingrese código a buscar: ");
                    String cBusq = sc.nextLine();
                    Producto hallado = inventario.buscarPorCodigo(cBusq);
                    System.out.println(hallado != null ? hallado : "No encontrado.");
                    break;
                case 4:
                    System.out.print("Ingrese código a eliminar: ");
                    inventario.eliminarLogico(sc.nextLine());
                    break;
            }
        } while (opcion != 5);
    }
}