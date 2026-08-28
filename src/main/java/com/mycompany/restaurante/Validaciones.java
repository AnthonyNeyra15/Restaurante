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
public class Validaciones {
    private Scanner s;

    public Validaciones(Scanner s) {
        this.s = s;
    }

   public String validacionNombreoPlato(String msg){
       String nombre="";
       while(true){
           System.out.print(msg);
           nombre=s.nextLine();
           if(!nombre.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")){
               System.err.println("ERROR: Solo Letras. Ingrese nuevamente.....");
           }else{
               
               break;
           }
       }
       return nombre;
   }
   
    public String validacionDNI(String msg, String msg2){
       String dni="";
       while(true){
           System.out.print(msg);
           dni=s.nextLine();
           if(!dni.matches("\\d{8}")){
               System.err.println("ERROR: Solo 8 digitos. Ingrese nuevamente.....");
           }else{
               System.out.println(msg2);
               break;
           }
       }
       return dni;
   }
    
     public String validacionCelular(String msg, String msg2){
       String cel="";
       while(true){
           System.out.print(msg);
           cel=s.nextLine();
           if(!cel.matches("9\\d{8}")){
               System.err.println("ERROR: Solo 9 digitos y que empiece por 9. Ingrese nuevamente.....");
           }else{
               System.out.println(msg2);
               break;
           }
       }
       return cel;
   }
     
      public String validacionCodigoCliente(String msg){
       String codcli="";
       while(true){
           System.out.print(msg);
           codcli=s.nextLine();
           if(!codcli.matches("CLI\\d{3}")){
               System.err.println("ERROR: Ingrese el codigo Cliente correctamente. Ingrese nuevamente.....");
           }else{
               
               break;
           }
       }
       return codcli;
   }
      
       public String validacionCodigoPlato(String msg){
       String codpla="";
       while(true){
           System.out.print(msg);
           codpla=s.nextLine();
           if(!codpla.matches("PLA\\d{3}")){
               System.err.println("ERROR: Ingrese el codigo del Plato correctamente. Ingrese nuevamente.....");
           }else{
           
               break;
           }
       }
       return codpla;
   }
       
       public String validacionCodigoPedido(String msg){
       String codped="";
       while(true){
           System.out.print(msg);
           codped=s.nextLine();
           if(!codped.matches("PED\\d{3}")){
               System.err.println("ERROR: Ingrese el codigo de Pedido correctamente. Ingrese nuevamente.....");
           }else{

               break;
           }
       }
       return codped;
   }
       
     public double validacionPrecioPlato(){
         double precio=0;
         while(true){
             try {
                 System.out.print("Ingrese precio del plato o bebida: ");
                precio=Double.parseDouble(s.nextLine());
                if(precio>0){
                    break;
                }else System.err.println("El plato o bebida debe tener un precio > 0");
             } catch (NumberFormatException e) {
                 System.err.println("Error en el formato. Solo numeros");  
             }            
         }
         return precio;
     }  
     
     public int validacionCantidaddePlato(){
         int cant=0;
         while(true){
             try {
                 System.out.print("Ingrse cantidad de pedidos: ");
                cant=Integer.parseInt(s.nextLine());
                if(cant>0){
                    break;
                }else System.err.println("Pedido debe ser >0");
             } catch (NumberFormatException e) {
                 System.err.println("Error en el formato. Solo numeros");  
             }            
         }
         return cant;
     }
     
     public int validacionCategoria(){
         int numero=0;
         while(true){
             try {
                 System.out.println("""
                                  Categorias: 
                                  1.Entrada
                                  2.Fondo
                                  3.Bebidas
                                  4.Postre""");
                 System.out.print("Ingrese numero de la categoria que desea registrar: ");
                numero=Integer.parseInt(s.nextLine());
                if(numero>=1 && numero<=4){
                    break;
                }else System.err.println("Numero de Categoria debe estar dentro del rango 1 - 4");
             } catch (NumberFormatException e) {
                 System.err.println("Error en el formato. Solo numeros");  
             }            
         }
         return numero;
     }
     
     
}
