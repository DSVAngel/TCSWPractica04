    /*
     * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
     */

    package org.uv.tcswpractica04;

    import org.hibernate.Session;
    import org.hibernate.Transaction;

    /**
     *
     * @author Sova
     */
    public class TCSWPractica0 {

        public static void main(String[] args) {
            Departamentos dep = new Departamentos();
            dep.setNombre("Sistemas");
            dep.setClave(2L);

            Empleados emp = new Empleados();
            emp.setNombre("Angel");
            emp.setDireccion("Av 888");
            emp.setTelefono("32323232");
            emp.setDepartamento(dep);
            emp.setClave(7L);

            Session session = HibernateUtils.getSession();
            Transaction t = session.beginTransaction();
            session.save(emp);
            t.commit();
            System.out.println("Se guardo");

            session.close();


        }
    }
