/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.restaurante;

import java.util.Scanner;

public class MenuRestaurante {

    private Scanner s;
    private SistemaCliente sisCli;
    private SistemaPlato sisPla;
    private SistemaDetallePedido sisDetallePedido;
    private SistemaPedido sisPedido;

    public MenuRestaurante(Scanner s) {
        this.s = s;

        sisCli = new SistemaCliente(s);
        sisPla = new SistemaPlato(s);

        sisDetallePedido = new SistemaDetallePedido(s, sisPla);

        sisPedido = new SistemaPedido(
                s,
                sisCli,
                sisDetallePedido
        );
    }

    public void ejecutar() {

        while (true) {

            System.out.println("""
                    
                    ==============================
                       SISTEMA DE RESTAURANTE
                    ==============================
                    1. Gestionar Clientes
                    2. Gestionar Platos
                    3. Gestionar Pedidos
                    4. Salir
                    ==============================
                    """);

            System.out.print("Seleccione una opcion: ");
            String opcion = s.nextLine();

            switch (opcion) {

                case "1" -> menuCliente();

                case "2" -> menuPlato();

                case "3" -> menuPedido();

                case "4" -> {
                    System.out.println("Saliendo del sistema...");
                    return;
                }

                default ->
                    System.out.println("Opcion no valida.");
            }
        }
    }

    private void menuCliente() {

        while (true) {

            System.out.println("""
                    
                    ==============================
                       GESTION DE CLIENTES
                    ==============================
                    1. Registrar Cliente
                    2. Mostrar Clientes
                    3. Buscar Cliente
                    4. Actualizar Cliente
                    5. Eliminar Cliente
                    6. Volver al menu principal
                    ==============================
                    """);

            System.out.print("Seleccione una opcion: ");
            String opcion = s.nextLine();

            switch (opcion) {

                case "1" -> sisCli.registroCliente();

                case "2" -> sisCli.mostrarCliente();

                case "3" -> sisCli.buscarCliente();

                case "4" -> sisCli.actualizarCliente();

                case "5" -> sisCli.eliminarCliente();

                case "6" -> {
                    return;
                }

                default ->
                    System.out.println("Opcion no valida.");
            }
        }
    }

    private void menuPlato() {

        while (true) {

            System.out.println("""
                    
                    ==============================
                       GESTION DE PLATOS
                    ==============================
                    1. Registrar Plato
                    2. Mostrar Platos
                    3. Buscar Plato
                    4. Actualizar Plato
                    5. Eliminar Plato
                    6. Volver al menu principal
                    ==============================
                    """);

            System.out.print("Seleccione una opcion: ");
            String opcion = s.nextLine();

            switch (opcion) {

                case "1" -> sisPla.registroPlato();

                case "2" -> sisPla.mostrarPlato();

                case "3" -> sisPla.buscarPlato();

                case "4" -> sisPla.actualizarPlato();

                case "5" -> sisPla.eliminarPlato();

                case "6" -> {
                    return;
                }

                default ->
                    System.out.println("Opcion no valida.");
            }
        }
    }

    private void menuPedido() {

        while (true) {

            System.out.println("""
                    
                    ==============================
                       GESTION DE PEDIDOS
                    ==============================
                    1. Registrar Pedido
                    2. Mostrar Pedidos
                    3. Buscar Pedido
                    4. Actualizar Pedido
                    5. Eliminar Pedido
                    6. Volver al menu principal
                    ==============================
                    """);

            System.out.print("Seleccione una opcion: ");
            String opcion = s.nextLine();

            switch (opcion) {

                case "1" -> sisPedido.registrarPedido();

                case "2" -> sisPedido.mostrarPedido();

                case "3" -> sisPedido.buscarPedido();

                case "4" -> sisPedido.actualizarPedido();

                case "5" -> sisPedido.eliminarPedido();

                case "6" -> {
                    return;
                }

                default ->
                    System.out.println("Opcion no valida.");
            }
        }
    }
}
