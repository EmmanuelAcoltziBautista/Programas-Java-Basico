/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.peluqueriaponi.logica;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToOne;

/**
 *
 * @author benji
 */
@Entity
public class mascota implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private int num_liente;
    @Basic
    private String nombre;
    private String raza;
    private String alergico;
    private String atencion_especial;
    private String opservaciones;
    @OneToOne
    private dueño undueño;

    public mascota() {
    }

    public mascota(int num_liente, String nombre, String raza, String alergico, String atencion_especial, String opservaciones, dueño undueño) {
        this.num_liente = num_liente;
        this.nombre = nombre;
        this.raza = raza;
        this.alergico = alergico;
        this.atencion_especial = atencion_especial;
        this.opservaciones = opservaciones;
        this.undueño = undueño;
    }

    public int getNum_liente() {
        return num_liente;
    }

    public void setNum_liente(int num_liente) {
        this.num_liente = num_liente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public String getAlergico() {
        return alergico;
    }

    public void setAlergico(String alergico) {
        this.alergico = alergico;
    }

    public String getAtencion_especial() {
        return atencion_especial;
    }

    public void setAtencion_especial(String atencion_especial) {
        this.atencion_especial = atencion_especial;
    }

    public String getOpservaciones() {
        return opservaciones;
    }

    public void setOpservaciones(String opservaciones) {
        this.opservaciones = opservaciones;
    }

    public dueño getUndueño() {
        return undueño;
    }

    public void setUndueño(dueño undueño) {
        this.undueño = undueño;
    }
    
}
