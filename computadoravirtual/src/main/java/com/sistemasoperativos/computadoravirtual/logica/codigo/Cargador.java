/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.sistemasoperativos.computadoravirtual.logica.codigo;

import com.sistemasoperativos.computadoravirtual.logica.codigo.BCP;
import java.util.List;

/**
 * Interfaz para el cargador de programas en la computadora virtual.
 *
 * @author Andrew López Herrera
 */
public interface Cargador {
    public BCP CargarPrograma(List<String> codigoBinario) throws Exception;
}
