/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.sistemasoperativos.computadoravirtual.logica.codigo;

import java.util.List;

/**
 * Interfaz para el compilador de código en la computadora virtual.
 *
 * @author Andrew López Herrera
 */
public interface Compilador {
    public List<String> Compilar(String codigo) throws Exception;
}
