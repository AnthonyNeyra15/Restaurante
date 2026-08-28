/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.restaurante;

import java.util.Scanner;
import java.util.ArrayList;

/**
 *
 * @author Anthony Paolo
 */
public class SistemaPedido {
    private Scanner s;
    private Validaciones v;
    private SistemaCliente sc;
    private ArrayList<Pedido> pedidos;
    private SistemaDetallePedido sdp;

    public SistemaPedido(Scanner s, SistemaCliente sc, SistemaDetallePedido sdp) {
        this.s = s;
        this.v = new Validaciones(s);
        this.sc=sc;
        this.pedidos=new ArrayList<>();
        this.sdp=sdp;
        
    }
    
    public void registrarPedido() {

    Cliente cliente = sc.buscadorCliente(
            "Ingrese Codigo de Cliente a Buscar: "
    );

    if (cliente == null) {
        return;
    }

    String codigoPedido = "";

    while (true) {

        codigoPedido = v.validacionCodigoPedido(
                "Ingrese codigo del Pedido a registrar: "
        );

        if (codigoPedidoExiste(codigoPedido)) {

            System.out.println(
                    "El codigo del pedido ya existe. Ingrese otro."
            );

        } else {
            break;
        }
    }

    Pedido pedido = new Pedido(codigoPedido, cliente);

    while (true) {

        pedido.getDetallepedido().add(
                sdp.registrarDetalle()
        );

        System.out.print(
                "¿Desea agregar otro detalle al pedido? (S/N): "
        );

        String respuesta = s.nextLine();

        if (respuesta.equalsIgnoreCase("N")) {
            break;
        }
    }

    pedidos.add(pedido);

    System.out.println("Pedido Registrado Correctamente");
}
    
   public void mostrarPedido(){
    System.out.println("Pedidos: ");

    if(pedidos.isEmpty()){
        System.out.println("No existen pedidos registrados.");
        return;
    }

    for(int i=0; i<pedidos.size(); i++){
        System.out.println("Pedido Numero " + (i + 1) + ": ");
        System.out.println(pedidos.get(i));
        System.out.println("-------------------------");
    }
}
    
   public void buscarPedido(){

    Pedido pedidoEncontrado = buscandoPedido(
            "Ingrese Codigo del Pedido que desea buscar: "
    );

    if(pedidoEncontrado != null){
        System.out.println(pedidoEncontrado);
    }
}
    
    public Pedido buscandoPedido(String msg){

    if(pedidos.isEmpty()){
        System.out.println("No hay pedidos registrados.");
        return null;
    }

    while(true){

        String codPedido = v.validacionCodigoPedido(msg);

        for(Pedido pedido : pedidos){

            if(pedido.getCodigoPedido().equals(codPedido)){
                return pedido;
            }
        }

        System.out.println(
                "No existe un pedido con ese codigo."
        );

        System.out.print(
                "¿Desea intentar nuevamente? (S/N): "
        );

        String respuesta = s.nextLine();

        if(respuesta.equalsIgnoreCase("N")){
            return null;
        }
    }
}
    
    public void eliminarPedido(){

    Pedido pedidoEncontrado = buscandoPedido(
            "Ingrese codigo de Pedido que desea eliminar: "
    );

    if(pedidoEncontrado != null){

        pedidos.remove(pedidoEncontrado);

        System.out.println("Pedido Eliminado");
    }
}
    
    public void actualizarPedido() {

    Pedido pedidoEncontrado = buscandoPedido(
            "Ingrese codigo de Pedido que desea actualizar: "
    );

    if (pedidoEncontrado == null) {
        System.out.println("Pedido no encontrado");
        return;
    }

    while (true) {

        System.out.println("\n--- ACTUALIZAR PEDIDO ---");
        System.out.println("1. Actualizar Cliente");
        System.out.println("2. Actualizar Detalle");
        System.out.println("3. Salir");

        System.out.print("Ingrese una opcion: ");
        String opcion = s.nextLine();

        switch (opcion) {

            case "1" -> {
                Cliente nuevoCliente = sc.buscadorCliente(
                        "Ingrese Codigo del nuevo Cliente: "
                );

                pedidoEncontrado.setCliente(nuevoCliente);

                System.out.println("Cliente actualizado correctamente.");
            }

            case "2" -> {

                if (pedidoEncontrado.getDetallepedido().isEmpty()) {
                    System.out.println("El pedido no tiene detalles.");
                    break;
                }

                System.out.println("\n--- DETALLES DEL PEDIDO ---");

                for (int i = 0; i < pedidoEncontrado.getDetallepedido().size(); i++) {
                    System.out.println("\nDetalle " + (i + 1));
                    System.out.println(
                            pedidoEncontrado.getDetallepedido().get(i)
                    );
                    System.out.println("--------------------------");
                }

                int posicion;

                while (true) {
                    try {
                        System.out.print(
                                "Ingrese el numero del detalle que desea actualizar: "
                        );

                        posicion = Integer.parseInt(s.nextLine());

                        if (posicion >= 1 &&
                            posicion <= pedidoEncontrado.getDetallepedido().size()) {
                            break;
                        }

                        System.out.println("Detalle fuera de rango.");

                    } catch (NumberFormatException e) {
                        System.out.println("Ingrese solamente numeros.");
                    }
                }

                DetallePedido detalle =
                        pedidoEncontrado.getDetallepedido().get(posicion - 1);

                System.out.println("\n--- DETALLE SELECCIONADO ---");
                System.out.println(detalle);

                System.out.println("\n¿Qué desea actualizar?");
                System.out.println("1. Plato");
                System.out.println("2. Cantidad");
                System.out.println("3. Observacion");

                System.out.print("Ingrese una opcion: ");
                String opcionDetalle = s.nextLine();

                switch (opcionDetalle) {

                    case "1" -> {
                        Plato nuevoPlato = sdp.buscarPlatoParaActualizar();

                        detalle.setPlato(nuevoPlato);

                        System.out.println("Plato actualizado correctamente.");
                    }

                    case "2" -> {
                        int nuevaCantidad =
                                v.validacionCantidaddePlato();

                        detalle.setCantidad(nuevaCantidad);

                        System.out.println("Cantidad actualizada correctamente.");
                    }

                    case "3" -> {
                        String nuevaObservacion =
                                v.validacionNombreoPlato(
                                        "Ingrese nueva observacion: "
                                );

                        detalle.setObservacion(nuevaObservacion);

                        System.out.println(
                                "Observacion actualizada correctamente."
                        );
                    }

                    default -> System.out.println("Opcion no valida.");
                }
            }

            case "3" -> {
                System.out.println("Actualizacion finalizada.");
                return;
            }

            default -> System.out.println("Opcion no valida.");
        }
    }
}
   
    public boolean codigoPedidoExiste(String codigoPedido) {

    for (Pedido pedido : pedidos) {

        if (pedido.getCodigoPedido().equals(codigoPedido)) {
            return true;
        }
    }

    return false;
}
}
    
