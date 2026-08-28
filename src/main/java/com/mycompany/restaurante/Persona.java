/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.restaurante;

/**
 *
 * @author Anthony Paolo
 */
public class Persona {
    private String nombre;
    private String dni;
    private String celular;

    public Persona(String nombre, String dni, String celular) {
        this.nombre = nombre;
        this.dni = dni;
        this.celular = celular;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    @Override
    public String toString() {
        return "Nombre= " + nombre + "\n" +
               "DNI= " + dni + "\n"+
               "Celular= " + celular;
    }
    
}
