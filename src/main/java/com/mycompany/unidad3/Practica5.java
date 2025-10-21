/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.unidad3;

import java.util.ArrayList;
import java.util.Stack;

/**
 *
 * @author Lab3
 */
public class Practica5 {

    public static void main(String[] args) {
        String cad = "((    56 ))";
        int cont = 0 , cont2 = 0;
        for (int i = 0; i < cad.length(); i++) {
            System.out.println(cad.charAt(i));
            if (cad.charAt(i) == '('){
                cont++;
            }
            if (cad.charAt(i) == ')'){
                cont2++;
            }
            
        }
    }
}
