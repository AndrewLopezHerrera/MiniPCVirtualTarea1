/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sistemasoperativos.computadoravirtual.logica.codigo;

import com.sistemasoperativos.computadoravirtual.logica.componentes.Conversor;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * Implementación básica del compilador de código para la computadora virtual.
 *
 * @author Andrew López Herrera
 */
public class CompiladorBasico implements Compilador{
    private Map<String, String> Instrucciones;
    private Map<String, String> Registros;
    private Conversor ConversorUtilizado;
    
    /**
     * Constructor del compilador.
     */
    public CompiladorBasico(){
        Registros = new HashMap<>();
        Registros.put("pc", "000");
        Registros.put("ir", "010");
        Registros.put("ac", "001");
        Registros.put("ax", "011");
        Registros.put("bx", "100");
        Registros.put("cx", "101");
        Registros.put("dx", "110");
        Instrucciones = new HashMap<>();
        Instrucciones.put("load", "001");
        Instrucciones.put("store", "010");
        Instrucciones.put("mov", "011");
        Instrucciones.put("sub", "100");
        Instrucciones.put("add", "101");
        ConversorUtilizado = new Conversor();
    }
    
    /**
     * Compila el código fuente en una lista de instrucciones en formato binario.
     *
     * @param codigo El código fuente a compilar.
     * @return Una lista de instrucciones en formato binario.
     * @throws Exception Si ocurre un error durante la compilación.
     */
    @Override
    public List<String> Compilar(String codigo) throws Exception{
        String codigoLimpio = codigo.replace(",", "");
        String[] listaCodigo = codigoLimpio.split("[\r\n]+");
        List<String> codigoArreglo = new ArrayList<>(Arrays.asList(listaCodigo));
        List<String> codigoFinal = new ArrayList<>();
        for(String instruccion : codigoArreglo){
            String instruccionBit = SeleccionarInstruccion(instruccion);
            codigoFinal.add(instruccionBit);
        }
        return codigoFinal;
    }

    /**
     * Selecciona la instrucción correspondiente a una línea de código.
     *
     * @param lineaInstruccion La línea de código a procesar.
     * @return La instrucción en formato binario.
     * @throws Exception Si ocurre un error al seleccionar la instrucción.
     */
    protected String SeleccionarInstruccion(String lineaInstruccion) throws Exception{
        String[] instruccionDividida = lineaInstruccion.split("[\\s,]+");
        List<String> codigoArreglo = new ArrayList<>(Arrays.asList(instruccionDividida));
        return TraducirInstruccionComun(codigoArreglo);
    }
    
    /**
     * Traduce una instrucción común a su representación en bits.
     *
     * @param linea La línea de código dividida en partes.
     * @return La instrucción en formato binario.
     * @throws Exception Si ocurre un error durante la traducción.
     */
    protected String TraducirInstruccionComun(List<String> linea) throws Exception{
        String bits = "";
        String instruccion = linea.get(0).toLowerCase();
        if(!Instrucciones.containsKey(instruccion)){
            throw new Exception("La instruccion "+ instruccion + "no existe");
        }
        bits += Instrucciones.get(instruccion);
        String registro = linea.get(1).toLowerCase();
        if(!Registros.containsKey(registro)){
            throw new Exception("El registro "+ registro + "no existe");
        }
        bits += Registros.get(registro);
        if(linea.size() == 2)
            return bits;
        if(linea.size() == 3 && instruccion.equals("mov")){
            Integer numero = Integer.parseInt(linea.get(2));
            bits += ConversorUtilizado.ConvertirIntegerABits(numero);
            return bits;
        }
        else
            throw new Exception("La instruccion " + instruccion + " solo tiene un argumento");
    }
}
