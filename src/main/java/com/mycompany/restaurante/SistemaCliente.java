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
public class SistemaCliente {
    private Scanner s;
    private Validaciones v;

    public SistemaCliente(Scanner s) {
        this.s = s;
        this.v = new Validaciones(s);
    }
    private ArrayList<Cliente> cli = new ArrayList<>();
    
    public void registroCliente(){
        String codCliente="";
        while(true){
            codCliente=v.validacionCodigoCliente("Ingrese Codigo de Cliente: ");
            boolean codexiste=codClienteexiste(codCliente);
            if(codexiste){
                System.out.println("El codigo ya existe. Ingrese Otro");
            }else{
                System.out.println("Ingresado Correctamente");
                break;}
        }
        
        String nombreCliente=v.validacionNombreoPlato("Ingrese nombre del Cliente: ");
        String dni="";
        while(true){
            dni=v.validacionDNI("Ingrese DNI: ", "");
            boolean dniexiste=dniExiste(dni);
            if(dniexiste){
                System.out.println("El DNI ya existe. Ingrese Otro");
            }else{
                System.out.println("Ingresado Correctamente");
                break;}
        }
        
        String celular=v.validacionCelular("Ingrese numero de Celular: ", "Ingreso correcto");
        
        Cliente cliente= new Cliente(codCliente, nombreCliente, dni, celular);
        cli.add(cliente);
        System.out.println("Cliente Registrado :)");
    }
    
    public void mostrarCliente(){
        System.out.println("Clientes: ");
        
        if(cli.isEmpty()){
            System.out.println("No Existe clientes Registrados");
            return;
        }
        
        for(int i=0;i<cli.size();i++){
            System.out.println("Cliente "+(i+1)+" :");
            System.out.println(cli.get(i));
            System.out.println("-------------------");
        }
    }
    
    public void buscarCliente(){
            Cliente clienteEncontrado=buscadorCliente("Ingrese Codigo a Buscar: ");
            if(clienteEncontrado != null){
                 System.out.println(clienteEncontrado); 
            }
                
    }
    
    public void actualizarCliente(){
            Cliente clienteEncontrado=buscadorCliente("Ingrese codigo para Actulizar: ");
            if(clienteEncontrado!=null){
                String nombre=v.validacionNombreoPlato("Ingrese nuevo nombre: ");
                String dni="";
                while(true){
                    dni=v.validacionDNI("Ingrese nuevo DNI: ", "");
                    Cliente clienteDni = buscarDniCliente(dni);
                    if(clienteDni==null){
                        break;
                        }
                    if(clienteDni==clienteEncontrado){
                        break;
                    }
                        System.out.println("Dni pertenece a otro cliente. Vuelva ingresar......");
                    }
                String celular=v.validacionCelular("Ingrese numero actualizado: ", "Correcto");
                clienteEncontrado.setNombre(nombre);
                clienteEncontrado.setDni(dni);
                clienteEncontrado.setCelular(celular);
                System.out.println("Cliente Actualizado");  
            }
                       
    }
    
    public void eliminarCliente(){
        Cliente clienteEncontrado=buscadorCliente("Ingrese el codigo del cliente que desea eliminar: ");
        if(clienteEncontrado!=null){
            cli.remove(clienteEncontrado);
            System.out.println("Cliente Eliminado");
        }
        
    }
    
    public Cliente buscadorCliente(String msg){
        Cliente encontrado=null;
        if(cli.isEmpty()){
            System.out.println("No se encuentra registrado ni un cliente");
            return encontrado;
        }
        
        while(true){
            String codigoCliente=v.validacionCodigoCliente(msg);
            for(Cliente c:cli){
            if(c.getCodigoCliente().equals(codigoCliente)){
                    encontrado=c;
                    return encontrado;
                }
            }
            if(encontrado==null){
                System.out.println("No existe cliente. Vuelve a ingresar.....");
            }
        }
        
    }
    
    public boolean codClienteexiste(String cod){
        for(Cliente c:cli){
            if(c.getCodigoCliente().equals(cod)){
                return true;
            }
        }
        return false;
    }
    
    public boolean dniExiste(String dni){
        for(Cliente c:cli){
            if(c.getDni().equals(dni)){
                return true;
            }
        }
        return false;
    }
    
    public Cliente buscarDniCliente(String dni){
        for(Cliente c:cli){
            if(c.getDni().equals(dni)){
                return c;
            }
        }
        return null;
    }
}
