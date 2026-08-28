/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.restaurante;

import java.util.Scanner;

/**
 *
 * @author Anthony Paolo
 */
public class SistemaDetallePedido {
    private Scanner s;
    private Validaciones v;
    private SistemaPlato sp;
    
    

    public SistemaDetallePedido(Scanner s, SistemaPlato sp) {
        this.s = s;
        this.v = new Validaciones(s);
        this.sp=sp;
        
    }
    
   public DetallePedido registrarDetalle(){
       Plato plato=sp.buscadorPlatoxNombre("Ingrese Nombre del Plato: ");
       int cantidad=v.validacionCantidaddePlato();
       String observaciones=v.validacionNombreoPlato("Ingrese los detalles que debe tener el plato: ");
       
      DetallePedido dp=new DetallePedido(plato, cantidad, observaciones);
      return dp;
       
   } 
   
    public Plato buscarPlatoParaActualizar() {

    return sp.buscadorPlatoxNombre(
            "Ingrese Nombre del nuevo Plato: "
    );}
}
