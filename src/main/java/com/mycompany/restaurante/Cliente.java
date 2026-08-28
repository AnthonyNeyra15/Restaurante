/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.restaurante;


/**
 *
 * @author Anthony Paolo
 */
public class Cliente extends Persona{
    private final String codigoCliente;

    public Cliente(String codigoCliente, String nombre, String dni, String celular) {
        super(nombre, dni, celular);
        this.codigoCliente = codigoCliente;
    }

    public String getCodigoCliente() {
        return codigoCliente;
    }

    @Override
    public String toString() {
        return "Codigo Cliente= " + codigoCliente + "\n"+ 
                super.toString();
    }
    
}
