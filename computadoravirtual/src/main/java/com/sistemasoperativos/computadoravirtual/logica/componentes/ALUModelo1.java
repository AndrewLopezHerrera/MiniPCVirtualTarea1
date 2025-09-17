/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sistemasoperativos.computadoravirtual.logica.componentes;

import com.sistemasoperativos.computadoravirtual.logica.componentes.ALU;

/**
 * Implementación de la Unidad Aritmético Lógica (ALU) de la computadora virtual.
 *
 * @author Andrew López Herrera
 */
public class ALUModelo1 implements ALU{
    /**
     * Suma dos números.
     *
     * @param num1 El primer número.
     * @param num2 El segundo número.
     * @return La suma de los dos números.
     */
    @Override
    public Integer Sumar(Integer num1, Integer num2){
        return num1 + num2;
    }
    
    /**
     * Resta dos números.
     *
     * @param num1 El primer número.
     * @param num2 El segundo número.
     * @return La resta de los dos números.
     */
    @Override
    public Integer Restar(Integer num1, Integer num2){
        return num1 - num2;
    }
}
