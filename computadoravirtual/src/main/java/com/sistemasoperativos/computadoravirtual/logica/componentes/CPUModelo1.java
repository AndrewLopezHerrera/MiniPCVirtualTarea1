/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sistemasoperativos.computadoravirtual.logica.componentes;

import com.sistemasoperativos.computadoravirtual.logica.componentes.CPU;

/**
 * Implementación del modelo 1 de la CPU de la computadora virtual.
 *
 * @author Andrew López Herrera
 */
public class CPUModelo1 implements CPU{
    private String PC;  //000
    private String AC;  //001
    private String IR;  //010
    private String AX;  //011
    private String BX;  //100
    private String CX;  //101
    private String DX;  //110
    private BUS BUSAsignado;
    private ALU ALUInstalada;
    private Conversor ConversorUtilizado;
    
    /**
     * Constructor de la CPUModelo1.
     * Inicializa los registros y asigna la ALU proporcionada.
     *
     * @param aluInstalada La ALU que se instalará en la CPU.
     */
    public CPUModelo1(ALU aluInstalada){
        ConversorUtilizado = new Conversor();
        PC = ConversorUtilizado.ConvertirIntegerABits(0);
        AC = ConversorUtilizado.ConvertirIntegerABits(0);
        IR = ConversorUtilizado.ConvertirIntegerABits(0);
        AX = ConversorUtilizado.ConvertirIntegerABits(0);
        BX = ConversorUtilizado.ConvertirIntegerABits(0);
        CX = ConversorUtilizado.ConvertirIntegerABits(0);
        DX = ConversorUtilizado.ConvertirIntegerABits(0);
        BUSAsignado = null;
        ALUInstalada = aluInstalada;
    }
    
    /**
     * Ejecuta la instrucción actualmente cargada en el registro IR.
     * Las instrucciones soportadas son:
     * 001 LOAD
     * 010 STORE
     * 011 MOV
     * 100 SUB
     * 101 ADD
     * @throws java.lang.Exception
     */
    @Override
    public void EjecutarInstruccion() throws Exception{
        String instruccion = IR.substring(0, 3);
        String informacion = IR.substring(3);
        switch(instruccion){
            case "001":
                DescargarDeDireccion(informacion);
                break;
            case "010":
                CargarEnDireccion(informacion);
                break;
            case "011":
                MoverValorRegistro(informacion);
                break;
            case "100":
                Restar(informacion);
                break;
            case "101":
                Sumar(informacion);
                break;
            default:
                throw new Exception("La instrucción " + instruccion + " no existe.");
        }
        ActualizarRegistros();
    }
    
    /**
     * Actualiza los registros PC e IR después de ejecutar una instrucción.
     *
     * @throws Exception Si ocurre un error al leer de la RAM.
     */
    private void ActualizarRegistros() throws Exception{
        IR = BUSAsignado.LeerDatoRAM(PC);
        Integer direccion = ConversorUtilizado.ConvertirBitsAInteger(PC);
        direccion += 1;
        PC = ConversorUtilizado.ConvertirIntegerABits(direccion);
    }
    
    /**
     * Escribe un valor en el registro especificado.
     * Los registros soportados son:
     * 000 PC
     * 001 AC
     * 010 IR
     * 011 AX
     * 100 BX
     * 101 CX
     * 110 DX
     *
     * @param informacion La información que contiene el registro y el valor a escribir.
     * @return true si la operación fue exitosa.
     * @throws Exception Si el registro no existe.
     */
    @Override
    public boolean EscribirRegistro(String informacion) throws Exception{
        String registro = informacion.substring(0, 3);
        String numero = informacion.substring(3);
        switch (registro){
            case "000":
                PC = numero;
                break;
            case "001":
                AC = numero;
                break;
            case "010":
                IR = numero;
                break;
            case "011":
                AX = numero;
                break;
            case "100":
                BX = numero;
                break;
            case "101":
                CX = numero;
                break;
            case "110":
                DX = numero;
                break;
            default:
                throw new Exception("No existe el registro " + registro);
        }
        return true;
    }
    
    /**
     * Lee el valor del registro especificado.
     * Los registros soportados son:
     * 000 PC
     * 001 AC
     * 010 IR
     * 011 AX
     * 100 BX
     * 101 CX
     * 110 DX
     *
     * @param informacion La información que contiene el registro a leer.
     * @return El valor del registro.
     * @throws Exception Si el registro no existe.
     */
    @Override
    public String LeerRegistro(String informacion) throws Exception{
        String registro = informacion.substring(0, 3);
        switch (registro){
            case "000":
                return PC;
            case "001":
                return AC;
            case "010":
                return IR;
            case "011":
                return AX;
            case "100":
                return BX;
            case "101":
                return CX;
            case "110":
                return DX;
        }
        throw new Exception("No existe el registro " + registro);
    }
    
    /**
     * Asigna un BUS a la CPU.
     *
     * @param busAsignado El BUS que se asignará a la CPU.
     */
    @Override
    public void AsignarBUS(BUS busAsignado){
        BUSAsignado = busAsignado;
    }

    /**
     * Carga un valor del registro AC en la dirección especificada de la memoria.
     *
     * @param informacion La información que contiene la dirección y el valor a cargar.
     * @return true si la operación fue exitosa.
     * @throws Exception Si ocurre un error al cargar el valor.
     */
    private boolean CargarEnDireccion(String informacion) throws Exception {
        String direccion = LeerRegistro(informacion);
        BUSAsignado.EscribirDatoRAM(direccion, AC);
        return true;
    }

    /**
     * Descarga un valor de la dirección especificada de la memoria al registro AC.
     *
     * @param informacion La información que contiene la dirección desde donde se descargará el valor.
     * @return true si la operación fue exitosa.
     * @throws Exception Si ocurre un error al descargar el valor.
     */
    private boolean DescargarDeDireccion(String informacion) throws Exception {
        String direccion = LeerRegistro(informacion);
        String numero = BUSAsignado.LeerDatoRAM(direccion);
        AC = numero;
        return true;
    }

    /**
     * Mueve un valor a un registro especificado.
     *
     * @param informacion La información que contiene el registro y el valor a mover.
     * @return true si la operación fue exitosa.
     * @throws Exception Si ocurre un error al mover el valor.
     */
    private boolean MoverValorRegistro(String informacion) throws Exception {
        EscribirRegistro(informacion);
        return true;
    }

    /**
     * Suma un valor al registro AC.
     *
     * @param informacion La información que contiene el valor a sumar.
     * @return El resultado de la suma.
     * @throws Exception Si ocurre un error al sumar el valor.
     */
    private Integer Sumar(String informacion) throws Exception{
        String bits = LeerRegistro(informacion);
        Integer param1 = ConversorUtilizado.ConvertirBitsAInteger(AC);
        Integer param2 = ConversorUtilizado.ConvertirBitsAInteger(bits);
        Integer resultado = ALUInstalada.Sumar(param1, param2);
        AC = ConversorUtilizado.ConvertirIntegerABits(resultado);
        return resultado;
    }

    /**
     * Resta un valor al registro AC.
     *
     * @param informacion La información que contiene el valor a restar.
     * @return El resultado de la resta.
     * @throws Exception Si ocurre un error al restar el valor.
     */
    private Integer Restar(String informacion) throws Exception{
        String bits = LeerRegistro(informacion);
        Integer param1 = ConversorUtilizado.ConvertirBitsAInteger(AC);
        Integer param2 = ConversorUtilizado.ConvertirBitsAInteger(bits);
        Integer resultado = ALUInstalada.Restar(param1, param2);
        AC = ConversorUtilizado.ConvertirIntegerABits(resultado);
        return resultado;
    }
}
