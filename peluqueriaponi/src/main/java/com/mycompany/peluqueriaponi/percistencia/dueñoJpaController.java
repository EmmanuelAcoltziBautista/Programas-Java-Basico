/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.peluqueriaponi.percistencia;

import com.mycompany.peluqueriaponi.logica.dueño;
import com.mycompany.peluqueriaponi.percistencia.exceptions.NonexistentEntityException;
import java.io.Serializable;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Query;
import javax.persistence.EntityNotFoundException;
import javax.persistence.Persistence;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

/**
 *
 * @author benji
 */
public class dueñoJpaController implements Serializable {

    public dueñoJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
  
     private EntityManagerFactory emf = null;
     
    public dueñoJpaController() {
        this.emf =Persistence.createEntityManagerFactory("peluqueria");
    }
    
    


    public EntityManager getEntityManager() {
       
        return emf.createEntityManager();
    }

    public void create(dueño dueño) {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            em.persist(dueño);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(dueño dueño) throws NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            dueño = em.merge(dueño);
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                int id = dueño.getId();
                if (finddueño(id) == null) {
                    throw new NonexistentEntityException("The due\u00f1o with id " + id + " no longer exists.");
                }
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void destroy(int id) throws NonexistentEntityException {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            dueño dueño;
            try {
                dueño = em.getReference(dueño.class, id);
                dueño.getId();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The due\u00f1o with id " + id + " no longer exists.", enfe);
            }
            em.remove(dueño);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<dueño> finddueñoEntities() {
        return finddueñoEntities(true, -1, -1);
    }

    public List<dueño> finddueñoEntities(int maxResults, int firstResult) {
        return finddueñoEntities(false, maxResults, firstResult);
    }

    private List<dueño> finddueñoEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(dueño.class));
            Query q = em.createQuery(cq);
            if (!all) {
                q.setMaxResults(maxResults);
                q.setFirstResult(firstResult);
            }
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    public dueño finddueño(int id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(dueño.class, id);
        } finally {
            em.close();
        }
    }

    public int getdueñoCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<dueño> rt = cq.from(dueño.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
