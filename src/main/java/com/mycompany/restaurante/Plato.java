/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.restaurante;

/**
 *
 * @author Anthony Paolo
 */
public class Plato {
    private final String codigoPlato;
    private String nombrePlato;
    private double precio;
    private String categoria;

    public Plato(String codigoPlato, String nombrePlato, double precio, String categoria) {
        this.codigoPlato = codigoPlato;
        this.nombrePlato = nombrePlato;
        this.precio = precio;
        this.categoria = categoria;
    }

    public String getNombrePlato() {
        return nombrePlato;
    }

    public void setNombrePlato(String nombrePlato) {
        this.nombrePlato = nombrePlato;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getCodigoPlato() {
        return codigoPlato;
    }
    

    @Override
    public String toString() {
        return "Codigo de Plato= " + codigoPlato + "\n"+
               "Nombre de Plato= " + nombrePlato + "\n" +
               "Precio= " + precio + "\n"+
               "Categoria= " + categoria;
    }
    
}
