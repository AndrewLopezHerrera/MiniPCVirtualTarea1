/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sistemasoperativos.computadoravirtual.logica.codigo;

import com.sistemasoperativos.computadoravirtual.logica.codigo.Cargador;
import com.sistemasoperativos.computadoravirtual.logica.codigo.BCP;
import com.sistemasoperativos.computadoravirtual.logica.componentes.BUS;
import com.sistemasoperativos.computadoravirtual.logica.componentes.Conversor;
import java.util.List;

/**
 * Implementación del cargador de programas para la computadora virtual.
 *
 * @author Andrew López Herrera
 */
public class CargadorModelo1 implements Cargador{
    private BUS BUSAsignado;
    private List<String> Programa;
    private Conversor ConversorUtilizado;
    
    /**
     * Constructor del cargador.
     *
     * @param busAsignado El BUS asignado para la comunicación con la CPU y la RAM.
     */
    public CargadorModelo1(BUS busAsignado){
        BUSAsignado = busAsignado;
        ConversorUtilizado = new Conversor();
    }

    /**
     * Carga un programa en la memoria.
     *
     * @param codigoBinario El código binario del programa a cargar.
     * @return El BCP del proceso creado.
     * @throws Exception Si ocurre un error al cargar el programa.
     */
    @Override
    public BCP CargarPrograma(List<String> codigoBinario) throws Exception{
        Programa = codigoBinario;
        Integer direccionInicio = CargarDatosEnMemoria();
        ActualizarRegistros(direccionInicio);
        BCP bcp = new BCP(direccionInicio, Programa.size());
        return bcp;
    }
    
    /**
     * Actualiza los registros de la CPU para iniciar la ejecución del programa.
     *
     * @param direccionInicio La dirección de inicio del programa en memoria.
     * @throws Exception Si ocurre un error al actualizar los registros.
     */
    private void ActualizarRegistros(Integer direccionInicio) throws Exception{
        String instruccion = Programa.get(0);
        BUSAsignado.EscribirDatoCPU("010" + instruccion);
        direccionInicio += 1;
        String siguienteDireccion = ConversorUtilizado.ConvertirIntegerABits(direccionInicio);
        BUSAsignado.EscribirDatoCPU("000" + siguienteDireccion);
    }
    
    /**
     * Carga los datos del programa en la memoria RAM.
     *
     * @return La dirección de inicio del programa en memoria.
     * @throws Exception Si ocurre un error al cargar los datos en memoria.
     */
    private Integer CargarDatosEnMemoria() throws Exception{
        Integer tamanoPrograma = Programa.size();
        if(tamanoPrograma > 80)
            throw new Exception("El programa es muy grande, debe contener a lo sumo 80 líneas.");
        Integer posicionPrograma = 0;
        while(true){
            Integer posicion = (int) (Math.random() * (99 - 19 + 1)) + 19;
            if(posicion + tamanoPrograma - 1 < 99){
                posicionPrograma = posicion;
                for(String instruccion : Programa){
                    String direccion = ConversorUtilizado.ConvertirIntegerABits(posicion);
                    BUSAsignado.EscribirDatoRAM(direccion, instruccion);
                    posicion++;
                }
                break;
            }
        }
        return posicionPrograma;
    }
}
