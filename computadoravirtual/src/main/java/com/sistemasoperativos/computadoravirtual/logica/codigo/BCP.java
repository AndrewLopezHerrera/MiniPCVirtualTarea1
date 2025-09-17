/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sistemasoperativos.computadoravirtual.logica.codigo;

import java.util.Map;

/**
 * Representa el Bloque de Control de Procesos (BCP) en la computadora virtual.
 *
 * @author Andrew López Herrera
 */
public class BCP {
    private Integer ID;
    private EstadoBCP Estado;
    private Integer DireccionInicio;
    private Integer Tamano;
    private static Integer CantidadCreados = 0;
    private String PC;
    private String IR;
    private String AC;
    private String AX;
    private String BX;
    private String CX;
    private String DX;
    private Control ControlActual;

    /**
     * Constructor del BCP.
     *
     * @param direccionInicio La dirección de inicio del proceso.
     * @param tamano El tamaño del proceso.
     */
    public BCP(Integer direccionInicio, Integer tamano){
        CantidadCreados++;
        ID = CantidadCreados;
        Estado = EstadoBCP.NUEVO;
        DireccionInicio = direccionInicio;
        Tamano = tamano;
    }
    
    /**
     * Actualiza los registros del BCP con los valores actuales de la CPU.
     */
    public void ActualizarRegistros() throws Exception{
        Map<String, String> registros = ControlActual.TraerRegistros();
        PC = registros.get("PC");
        IR = registros.get("IR");
        AC = registros.get("AC");
        AX = registros.get("AX");
        BX = registros.get("BX");
        CX = registros.get("CX");
        DX = registros.get("DX");
    }

    public Integer getID() {
        return ID;
    }

    public void setID(Integer ID) {
        this.ID = ID;
    }

    public EstadoBCP getEstado() {
        return Estado;
    }

    public void setEstado(EstadoBCP Estado) {
        this.Estado = Estado;
    }

    public Integer getDireccionInicio() {
        return DireccionInicio;
    }

    public void setDireccionInicio(Integer DireccionInicio) {
        this.DireccionInicio = DireccionInicio;
    }

    public Integer getTamano() {
        return Tamano;
    }

    public void setTamano(Integer Tamano) {
        this.Tamano = Tamano;
    }

    public static Integer getCantidadCreados() {
        return CantidadCreados;
    }

    public static void setCantidadCreados(Integer CantidadCreados) {
        BCP.CantidadCreados = CantidadCreados;
    }

    public String getPC() {
        return PC;
    }

    public void setPC(String PC) {
        this.PC = PC;
    }

    public String getIR() {
        return IR;
    }

    public void setIR(String IR) {
        this.IR = IR;
    }

    public String getAC() {
        return AC;
    }

    public void setAC(String AC) {
        this.AC = AC;
    }

    public String getAX() {
        return AX;
    }

    public void setAX(String AX) {
        this.AX = AX;
    }

    public String getBX() {
        return BX;
    }

    public void setBX(String BX) {
        this.BX = BX;
    }

    public String getCX() {
        return CX;
    }

    public void setCX(String CX) {
        this.CX = CX;
    }

    public String getDX() {
        return DX;
    }

    public void setDX(String DX) {
        this.DX = DX;
    }

    public Control getControlActual() {
        return ControlActual;
    }

    public void setControlActual(Control ControlActual) {
        this.ControlActual = ControlActual;
    }
}
