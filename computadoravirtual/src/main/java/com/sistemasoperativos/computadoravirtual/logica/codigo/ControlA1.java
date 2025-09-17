/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sistemasoperativos.computadoravirtual.logica.codigo;

import com.sistemasoperativos.computadoravirtual.logica.codigo.Control;
import com.sistemasoperativos.computadoravirtual.logica.codigo.Cargador;
import com.sistemasoperativos.computadoravirtual.logica.codigo.BCP;
import com.sistemasoperativos.computadoravirtual.logica.componentes.BUS;
import com.sistemasoperativos.computadoravirtual.logica.componentes.Conversor;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Implementación del controlador de la computadora virtual para el modelo A1.
 *
 * @author Andrew López Herrera
 */
public class ControlA1 implements Control{
    private BUS BUSAsignado;
    private BCP ProgramaActual;
    private Compilador CompiladorAsignado;
    private Cargador CargadorAsignado;
    private Conversor ConversorUtilizado;

    /**
     * Constructor del controlador.
     *
     * @param BUSAsignado El BUS asignado a la computadora virtual.
     * @param CompiladorAsignado El compilador asignado a la computadora virtual.
     * @param CargadorAsignado El cargador asignado a la computadora virtual.
     */
    public ControlA1(BUS BUSAsignado, Compilador CompiladorAsignado, Cargador CargadorAsignado) {
        this.ConversorUtilizado = new Conversor();
        this.BUSAsignado = BUSAsignado;
        this.CompiladorAsignado = CompiladorAsignado;
        this.CargadorAsignado = CargadorAsignado;
    }

    /**
     * Carga un programa en la memoria.
     *
     * @param programa El código fuente del programa a cargar.
     * @return Una lista de instrucciones en formato binario.
     * @throws Exception Si ocurre un error al cargar el programa.
     */
    @Override
    public List<String> CargarPrograma(String programa) throws Exception{
        List<String> codigoBinario = CompiladorAsignado.Compilar(programa);
        ProgramaActual = CargadorAsignado.CargarPrograma(codigoBinario);
        ProgramaActual.setControlActual(this);
        ProgramaActual.ActualizarRegistros();
        return codigoBinario;
    }
    
    /**
     * Ejecuta una instrucción en la computadora virtual.
     *
     * @throws Exception Si ocurre un error al ejecutar la instrucción.
     */
    @Override
    public void EjecutarInstruccion() throws Exception{
        BUSAsignado.EjecutarInstruccionCPU();
        ProgramaActual.ActualizarRegistros();
    }
    
    /**
     * Trae los registros de la computadora virtual.
     *
     * @return Un mapa con los nombres y valores de los registros.
     * @throws Exception Si ocurre un error al traer los registros.
     */
    @Override
    public Map<String, String> TraerRegistros() throws Exception{
        Map<String, String> registros = new HashMap<>();
        registros.put("PC", BUSAsignado.LeerDatoCPU("000"));
        registros.put("AC", BUSAsignado.LeerDatoCPU("001"));
        registros.put("IR", BUSAsignado.LeerDatoCPU("010"));
        registros.put("AX", BUSAsignado.LeerDatoCPU("011"));
        registros.put("BX", BUSAsignado.LeerDatoCPU("100"));
        registros.put("CX", BUSAsignado.LeerDatoCPU("101"));
        registros.put("DX", BUSAsignado.LeerDatoCPU("110"));
        return registros;
    }
    
    /**
     * Trae la memoria de la computadora virtual.
     *
     * @return Un mapa con las posiciones de memoria y sus valores.
     * @throws Exception Si ocurre un error al traer la memoria.
     */
    @Override
    public Map<Integer, String> TraerMemoria() throws Exception{
        Map<Integer, String> memoria = new HashMap<>();
        for(int posicion = 0; posicion < 100; posicion += 1){
            String bits = ConversorUtilizado.ConvertirIntegerABits(posicion);
            String informacion = BUSAsignado.LeerDatoRAM(bits);
            memoria.put(posicion, informacion);
        }
        return memoria;
    }
    
    /**
     * Trae los datos del BCP de la computadora virtual.
     *
     * @return Un mapa con los datos del BCP.
     * @throws Exception Si ocurre un error al traer los datos del BCP.
     */
    public Map<String, String> TraerDatosBCP() throws Exception{
        Map<String, String> datos = new HashMap<>();
        datos.put("ID", ProgramaActual.getID().toString());
        datos.put("ESTADO", ProgramaActual.getEstado().toString());
        datos.put("PC", ProgramaActual.getPC());
        datos.put("TAMANO", ProgramaActual.getTamano().toString());
        datos.put("INICIO", ProgramaActual.getDireccionInicio().toString());
        return datos;
    }
}
