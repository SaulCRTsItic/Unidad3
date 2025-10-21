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
public class Practica4 {
   static ArrayList<Integer> nextElementoGrande(int[] arr) {

        int n = arr.length;//tamaño vector origen
        ArrayList<Integer> res = new ArrayList<>();
        Stack<Integer> stk = new Stack<>();

        // se inicializa el vector res
        //con -1 para todos los elementos
        for (int i = 0; i < n; i++) {
            res.add(-1);
        }

        for (int i = n - 1; i >= 0; i--) {

            // Hacer Pop a los elementos de la pila que son menores o iguales al
            // elemento que estamos revisando en el vector
            while (!stk.isEmpty() && stk.peek() <= arr[i]) {
                stk.pop();
            }

            // Si la pila no está vacia, el elemento del tope
            // es el elemento mas grande siguiente
            if (!stk.isEmpty()) {
                res.set(i, stk.peek());
            }

            // Push el elemento en el tope de la pila
            stk.push(arr[i]);
        }

        return res;
    }

    public static void main(String[] args) {
        int[] arr = { 9, 25, 2, 14, 6, 0, 29 };
        ArrayList<Integer> res = nextElementoGrande(arr);
        System.out.println(res);
    }
   
    
}
