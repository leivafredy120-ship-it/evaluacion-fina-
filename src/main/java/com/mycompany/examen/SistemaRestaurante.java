/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.examen;

package restaurante;
import java.util.ArrayList;
import java.util.Scanner;

public class Restaurante {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        int totalProductos = 0;
        int cantidad;
        double totalGeneral = 0;
        double precio;
        String continuar,codigo;
        
        ArrayList<registroDeRestaurante> listaPedidos = new ArrayList<>();
        
        
        System.out.println("=== SISTEMA DE PEDIDOS DEL RESTAURANTE LOS 3 COCHINITOS ===\n");
        
        do {
            System.out.println("Ingrese los datos del pedido:");
            
            System.out.print("Codigo: ");
            codigo = scanner.nextLine();
            
            System.out.print("Alimento: ");
            String alimento = scanner.nextLine();
            
            System.out.print("Cantidad: ");
            cantidad = scanner.nextInt();
            
            System.out.print("Precio unitario: Q");
            precio = scanner.nextDouble();
            scanner.nextLine();
            
            registroDeRestaurante ped = new registroDeRestaurante(codigo, alimento, cantidad, precio);
            listaPedidos.add(ped);
            
            System.out.print("\nDesea continuar ingresando datos? (si/no): ");
            continuar = scanner.nextLine();
            System.out.println();
            
        } while (continuar.equalsIgnoreCase("si"));
        
        System.out.println("\n========================================");
        System.out.println("            PEDIDOS REGISTRADOS");
        System.out.println("========================================");
        System.out.println("Total de registros: " + listaPedidos.size() + "\n");
        
        for (int i = 0; i < listaPedidos.size(); i++) {
            System.out.println((i + 1) + ". " + listaPedidos.get(i));
        }
        
        System.out.println("\n========================================");
        

        for (registroDeRestaurante ped : listaPedidos) {
            totalProductos += ped.getCantidad();
            totalGeneral += ped.calcularTotal();
        }
        
        System.out.println("Total de productos: " + totalProductos);
        System.out.println("Total general a pagar: Q" + String.format("%.2f", totalGeneral));
        System.out.println("========================================");

    }
}