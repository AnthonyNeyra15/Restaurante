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
public class SistemaPlato {
    private Scanner s;
    private Validaciones v;

    public SistemaPlato(Scanner s) {
        this.s = s;
        this.v = new Validaciones(s);
    }
    private ArrayList<Plato> pla= new ArrayList<>();
    
    public void registroPlato(){
        String codPlato="";
        while(true){
            codPlato=v.validacionCodigoPlato("Ingrese Codigo del Plato: ");
            if(codPlatoExiste(codPlato)){
                System.out.println("El codigo ya existe. Ingrese Otro");
            }else{
                System.out.println("Ingresado Correctamente");
                break;}
        }
        
        String nombrePlato="";
        while(true){
            nombrePlato=v.validacionNombreoPlato("Ingrese nombre del Plato: ");
            if(nombrePlatoExiste(nombrePlato)){
                System.out.println("Este Plato ya esta registrado. Ingrese Otro.....");
            }else{
                System.out.println("Ingresado Correctamente");
                break;}
        }
        double precio=v.validacionPrecioPlato();
        int numeroCategoria=v.validacionCategoria();
        String categoria=seleccionCategoria(numeroCategoria);
        
        Plato plato=new Plato(codPlato, nombrePlato, precio, categoria);
        pla.add(plato);
        System.out.println("Plato Registrado :)");
    }
    
    public void mostrarPlato(){
        System.out.println("Clientes: ");
        
        if(pla.isEmpty()){
            System.out.println("No Existe Plato Registrados");
            return;
        }
        
        for(int i=0;i<pla.size();i++){
            System.out.println("Plato "+(i+1)+" :");
            System.out.println(pla.get(i));
            System.out.println("-------------------");
        }
    }
    
    public void buscarPlato(){
            Plato platoEncontrado=buscadorPlato("Ingrese Codigo de plato a Buscar: ");
            if(platoEncontrado != null){
                 System.out.println(platoEncontrado); 
            }
                
    }
    
    public void actualizarPlato(){
        Plato platoEncontrado=buscadorPlato("Ingrese codigo de plato que desea actualizar: ");
        if(platoEncontrado!=null){
            String nombrePlato=v.validacionNombreoPlato("Ingrese nombre del Plato: ");
            double precio=v.validacionPrecioPlato();
            int numCategoria=v.validacionCategoria();
            String categoria=seleccionCategoria(numCategoria);
            platoEncontrado.setNombrePlato(nombrePlato);
            platoEncontrado.setPrecio(precio);
            platoEncontrado.setCategoria(categoria);
            
        }
        System.out.println("Plato actualizado con Exito");
    }
    
    public void eliminarPlato(){
        Plato platoEncontrado=buscadorPlato("Ingrese el codigo del plato que desea eliminar: ");
        if(platoEncontrado!=null){
            pla.remove(platoEncontrado);
            System.out.println("Plato Eliminado");
        }
        
    }
    
    public Plato buscadorPlato(String msg){
        Plato encontrado=null;
        if(pla.isEmpty()){
            System.out.println("No se encuentra registrado ni un Plato");
            return encontrado;
        }
        
        while(true){
            String codigoplato=v.validacionCodigoPlato(msg);
            for(Plato p:pla){
            if(p.getCodigoPlato().equals(codigoplato)){
                    encontrado=p;
                    return encontrado;
                }
            }
            if(encontrado==null){
                System.out.println("No existe Plato. Vuelve a ingresar.....");
            }
        }
        
    }
    
    public Plato buscadorPlatoxNombre(String msg){
        Plato encontrado=null;
        if(pla.isEmpty()){
            System.out.println("No se encuentra registrado ni un Plato");
            return encontrado;
        }
        
        while(true){
            String nombrePlato=v.validacionNombreoPlato(msg);
            for(Plato p:pla){
            if(p.getNombrePlato().equals(nombrePlato)){
                    encontrado=p;
                    return encontrado;
                }
            }
            if(encontrado==null){
                System.out.println("No existe Plato. Vuelve a ingresar.....");
            }
        }
        
    }
    
     public boolean codPlatoExiste(String cod){
        for(Plato p:pla){
            if(p.getCodigoPlato().equals(cod)){
                return true;
            }
        }
        return false;
    }
     
     public boolean nombrePlatoExiste(String nom){
        for(Plato p:pla){
            if(p.getNombrePlato().equals(nom)){
                return true;
            }
        }
        return false;
    }
     
     public String seleccionCategoria(int num){
         String categoria="";
         switch (num) {
             case 1 -> categoria="Entrada";
             case 2 -> categoria="Fondo";
             case 3 -> categoria="Bebida";
             case 4 -> categoria="Postre";
         }
         return categoria;
     }
}
