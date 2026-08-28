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
public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        MenuRestaurante menu = new MenuRestaurante(s);

        menu.ejecutar();
    }
}
