/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.restaurante;

/**
 *
 * @author Anthony Paolo
 */
public class DetallePedido {
    private Plato plato;
    private int cantidad;
    private String observacion;

    public DetallePedido(Plato plato, int cantidad, String observacion) {
        this.plato = plato;
        this.cantidad = cantidad;
        this.observacion = observacion;
    }

    public Plato getPlato() {
        return plato;
    }

    public void setPlato(Plato plato) {
        this.plato = plato;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }
    
    public double calcularSubtotal(){
        return plato.getPrecio() * cantidad;
    }

    @Override
    public String toString() {
        return "Plato: " + plato + "\n"+
                "Cantidad: " +cantidad +"\n"+
                "Observacion: " +observacion +"\n"+
                "Subtotal: " +calcularSubtotal();
    }
    
}
