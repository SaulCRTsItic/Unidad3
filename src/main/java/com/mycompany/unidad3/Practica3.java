/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.unidad3;

import java.util.LinkedList;
import java.util.Stack;

/**
 *
 * @author Lab3
 */
public class Practica3 {
    public static void main(String[] args) {
        LinkedList <String> nombresAlumnos = new LinkedList();
        nombresAlumnos.add("Maria");
        nombresAlumnos.add("Jose");
        nombresAlumnos.add("Jesus");
        
        System.out.println(nombresAlumnos);
        
        nombresAlumnos.add(1, "Chamuco");
        
        System.out.println(nombresAlumnos);
        
        nombresAlumnos.push("Dios");
        
        System.out.println(nombresAlumnos);
        
        Stack <String> pila = new Stack ();
        
        pila.push("Maria");
        pila.push("Jose");
        pila.push("Jesus");
        
        System.out.println(pila);
        
        pila.push("Zyanya");
        
        System.out.println(pila.peek());
    }
    
    
    
}
