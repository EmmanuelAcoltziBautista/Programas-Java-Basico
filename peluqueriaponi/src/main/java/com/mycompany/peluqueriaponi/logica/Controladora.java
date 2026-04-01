/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.peluqueriaponi.logica;

import com.mycompany.peluqueriaponi.percistencia.Controladorapercis;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

/**
 *
 * @author benji
 */
public class Controladora {
Controladorapercis con=new Controladorapercis();

    public void guardar(String nombremasco, String raza, String color, String observaciones, String Nombredue, String cel, String alergico, String aten) {
       dueño du= new dueño();
       du.setNombre(Nombredue);
       du.setCelular(cel);
       
       mascota mas=new mascota();
       mas.setNombre(nombremasco);
       mas.setRaza(raza);
       mas.setOpservaciones(observaciones);
       mas.setAlergico(alergico);
       mas.setAtencion_especial(aten);
       mas.setUndueño(du);
       con.guardar(du,mas);
    }

    public List<mascota> traermascotas() {
        
       return con.traer();
    }

    public void borrarcliente(int num_cliente) {
        con.borrarmascota(num_cliente);
    }

    public void editar( int numero_ide) {
        con.editar(numero_ide);
    }

    public mascota traermascota(int numcliente) {
       return  con.trearmasco(numcliente);
    }

    public void modificar(mascota masco, String nombremasco, String raza, String color, String observaciones, String Nombredue, String cel, String alergico, String aten) {
        masco.setNombre(nombremasco);
        masco.setRaza(raza);
        masco.setOpservaciones(observaciones);
        masco.setAtencion_especial(aten);
        masco.setAlergico(alergico);
        con.modificarmascota(masco);
        dueño du=this.buscardueño(masco.getUndueño().getId());
        du.setCelular(cel);
        du.setNombre(Nombredue);
        this.modificardueño(du);
     JFrame f;  
 
    f=new JFrame();  
    JOptionPane.showMessageDialog(f,"EDICION CON ECXITO");  
  
    }

    private dueño buscardueño(int id) {
        return con.traerdueño(id);
    }

    private void modificardueño(dueño du) {
        con.modificardueño(du);
    }

    private void OptionPaneExample() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

   }

   

   

    
    

