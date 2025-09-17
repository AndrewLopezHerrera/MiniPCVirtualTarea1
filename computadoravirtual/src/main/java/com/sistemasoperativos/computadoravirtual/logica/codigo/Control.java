/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package com.sistemasoperativos.computadoravirtual.logica.codigo;

import java.util.List;
import java.util.Map;

/**
 * Interfaz para el controlador de la computadora virtual.
 *
 * @author Andrew López Herrera
 */
public interface Control {
    public List<String> CargarPrograma(String programa) throws Exception;
    public void EjecutarInstruccion() throws Exception;
    public Map<String, String> TraerRegistros() throws Exception;
    public Map<Integer, String> TraerMemoria() throws Exception;
    public Map<String, String> TraerDatosBCP() throws Exception;
}
