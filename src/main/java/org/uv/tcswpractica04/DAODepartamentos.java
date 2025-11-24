/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.uv.tcswpractica04;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 *
 * @author Sova
 */
public class DAODepartamentos implements IDAOGeneral<Departamentos, Long> {

    @Override
    public boolean guardar(Departamentos pojo) {
        Session session = HibernateUtils.getSession();
        Transaction t = null;
        try {
            t = session.beginTransaction();
            session.save(pojo);
            t.commit();
            return true;
        } catch (Exception e) {
            if (t != null) {
                t.rollback();
            }
            e.printStackTrace();
            return false;
        } finally {
            session.close();
        }
    }

    @Override
    public Departamentos eliminar(Long id) {
        Session session = HibernateUtils.getSession();
        Transaction t = null;
        Departamentos dep = null;
        try {
            t = session.beginTransaction();
            dep = session.get(Departamentos.class, id);
            if (dep != null) {
                session.delete(dep);
            }
            t.commit();
        } catch (Exception e) {
            if (t != null) {
                t.rollback();
            }
            e.printStackTrace();
        } finally {
            session.close();
        }
        return dep;
    }

    @Override
    public Departamentos modificar(Departamentos pojo, Long id) {
        Session session = HibernateUtils.getSession();
        Transaction t = null;
        Departamentos dep = null;
        try {
            t = session.beginTransaction();
            dep = session.get(Departamentos.class, id);
            if (dep != null) {
                dep.setNombre(pojo.getNombre());
                dep.setEmpleados(pojo.getEmpleados());
                session.update(dep);
            }
            t.commit();
        } catch (Exception e) {
            if (t != null) {
                t.rollback();
            }
            e.printStackTrace();
        } finally {
            session.close();
        }
        return dep;
    }

    @Override
    public Departamentos findByID(Long id) {
        Session session = HibernateUtils.getSession();
        Departamentos dep = null;
        try {
            dep = session.get(Departamentos.class, id);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            session.close();
        }
        return dep;
    }

    @Override
    public List<Departamentos> findAll() {
        Session session = HibernateUtils.getSession();
        List<Departamentos> departamentos = null;
        try {
            departamentos = session.createQuery("FROM Departamentos").list();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            session.close();
        }
        return departamentos;
    }

    public List<Empleados> findByDepartamento(Long idDepartamento) {
        Session session = HibernateUtils.getSession();
        List<Empleados> empleados = null;
        try {
            empleados = session.createQuery(
                    "FROM Empleados e WHERE e.departamento.clave = :idDepartamento", Empleados.class)
                    .setParameter("idDepartamento", idDepartamento)
                    .list();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            session.close();
        }
        return empleados;
    }

    
}
