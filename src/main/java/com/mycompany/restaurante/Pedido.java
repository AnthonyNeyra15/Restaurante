/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.restaurante;
import java.util.ArrayList;

/**
 *
 * @author Anthony Paolo
 */
public class Pedido {
    private final String codigoPedido;
    private Cliente cliente;
    private ArrayList<DetallePedido> detallepedido;

    public Pedido(String codigoPedido, Cliente cliente) {
        this.codigoPedido = codigoPedido;
        this.cliente = cliente;
        this.detallepedido = new ArrayList<>();
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public ArrayList<DetallePedido> getDetallepedido() {
        return detallepedido;
    }


    public String getCodigoPedido() {
        return codigoPedido;
    }

    @Override
    public String toString() {
        return "Codigo Pedido= " + codigoPedido + "\n"+
                "Cliente: " +cliente.getNombre() +"\n"+
                "Detalle del Pedido: "+"\n" +detallepedido;
    }
    
}
