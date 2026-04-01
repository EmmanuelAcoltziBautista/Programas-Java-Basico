/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.peluqueriaponi.percistencia;

import com.mycompany.peluqueriaponi.logica.dueño;
import com.mycompany.peluqueriaponi.logica.mascota;
import com.mycompany.peluqueriaponi.percistencia.exceptions.NonexistentEntityException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author benji
 */
public class Controladorapercis {
dueñoJpaController d1=new dueñoJpaController();
mascotaJpaController m1=new mascotaJpaController();
   

    public void guardar(dueño du, mascota mas) {
        d1.create(du);
        m1.create(mas);
    }

    public List<mascota> traer() {
        
        return m1.findmascotaEntities();
        
    }

    public void borrarmascota(int num_cliente)  {
    try {
        m1.destroy(num_cliente);
    } catch (NonexistentEntityException ex) {
        Logger.getLogger(Controladorapercis.class.getName()).log(Level.SEVERE, null, ex);
    }
    }

    public void editar(int numero_ide) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

   

    public mascota trearmasco(int numcliente) {
     return  m1.findmascota(numcliente);
    }

    public void modificarmascota(mascota masco)  {
    try {
        m1.edit(masco);
    } catch (Exception ex) {
        Logger.getLogger(Controladorapercis.class.getName()).log(Level.SEVERE, null, ex);
    }
    }

    public dueño traerdueño(int id) {
      return  d1.finddueño(id);
    }

    public void modificardueño(dueño du) {
    try {
        d1.edit(du);
    } catch (Exception ex) {
        Logger.getLogger(Controladorapercis.class.getName()).log(Level.SEVERE, null, ex);
    }
    }

    
}
