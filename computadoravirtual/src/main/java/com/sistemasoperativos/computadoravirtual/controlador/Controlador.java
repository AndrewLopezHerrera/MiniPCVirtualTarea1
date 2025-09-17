/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sistemasoperativos.computadoravirtual.controlador;

import com.sistemasoperativos.computadoravirtual.logica.codigo.Cargador;
import com.sistemasoperativos.computadoravirtual.logica.codigo.CargadorModelo1;
import com.sistemasoperativos.computadoravirtual.logica.codigo.Compilador;
import com.sistemasoperativos.computadoravirtual.logica.codigo.CompiladorBasico;
import com.sistemasoperativos.computadoravirtual.logica.codigo.Control;
import com.sistemasoperativos.computadoravirtual.logica.codigo.ControlA1;
import com.sistemasoperativos.computadoravirtual.logica.componentes.ALU;
import com.sistemasoperativos.computadoravirtual.logica.componentes.ALUModelo1;
import com.sistemasoperativos.computadoravirtual.logica.componentes.BUS;
import com.sistemasoperativos.computadoravirtual.logica.componentes.BUSModelo1;
import com.sistemasoperativos.computadoravirtual.logica.componentes.CPU;
import com.sistemasoperativos.computadoravirtual.logica.componentes.CPUModelo1;
import com.sistemasoperativos.computadoravirtual.logica.componentes.RAM;
import com.sistemasoperativos.computadoravirtual.logica.componentes.RAMModelo1;
import java.util.List;
import java.util.Map;



/**
 * Controlador de la computadora virtual, encargado de manejar las interacciones entre la vista y el modelo.
 * 
 * @author Andrew López Herrera
 */
public class Controlador {
    private Control ControlAsignado;

    /**
     * Constructor del controlador, inicializa los componentes de la computadora virtual.
     */
    public Controlador() throws Exception{
        ALU alu = new ALUModelo1();
        CPU cpu = new CPUModelo1(alu);
        RAM ram = new RAMModelo1(100);
        BUS bus = new BUSModelo1(ram, cpu);
        cpu.AsignarBUS(bus);
        Cargador cargador = new CargadorModelo1(bus);
        Compilador compilador = new CompiladorBasico();
        ControlAsignado = new ControlA1(bus, compilador, cargador);
    }

    /**
     * Ejecuta una instrucción en la computadora virtual.
     */
    public void EjecutarInstruccion() throws Exception{
        ControlAsignado.EjecutarInstruccion();
    }

    /**
     * Carga un programa en la computadora virtual.
     */
    public List<String> CargarPrograma(String programa) throws Exception{
        return ControlAsignado.CargarPrograma(programa);
    }

    /**
     * Trae los registros de la computadora virtual.
     */
    public Map<String, String> TraerRegistros() throws Exception{
        return ControlAsignado.TraerRegistros();
    }
    
    /**
     * Trae la memoria de la computadora virtual.
     */
    public Map<Integer, String> TraerMemoria() throws Exception{
        return ControlAsignado.TraerMemoria();
    }
    
    /**
     * Trae los datos del BCP de la computadora virtual.
     */
    public Map<String, String> TraerDatosBCP() throws Exception{
        return ControlAsignado.TraerDatosBCP();
    }
}
