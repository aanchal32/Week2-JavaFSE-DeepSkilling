package com.example.springdatajpademo.config;

import com.example.springdatajpademo.entity.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class HibernateComparisonDemo {

    @PersistenceContext
    private EntityManager entityManager;

    public Integer hibernateWay_CreateEmployee(Employee employee) {
        Session session = entityManager.unwrap(Session.class);
        Transaction tx = null;
        Integer employeeID = null;

        try {
            tx = session.beginTransaction();
            employeeID = (Integer) session.save(employee);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            log.error("Error saving employee: {}", e.getMessage(), e);
            throw e;
        } finally {
            session.close();
        }

        return employeeID;
    }

    public Employee hibernateWay_GetEmployee(Integer id) {
        Session session = entityManager.unwrap(Session.class);
        try {
            return session.get(Employee.class, id);
        } finally {
            session.close();
        }
    }

    public void hibernateWay_UpdateEmployee(Employee employee) {
        Session session = entityManager.unwrap(Session.class);
        Transaction tx = null;

        try {
            tx = session.beginTransaction();
            session.update(employee);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        } finally {
            session.close();
        }
    }

    public void hibernateWay_DeleteEmployee(Integer id) {
        Session session = entityManager.unwrap(Session.class);
        Transaction tx = null;

        try {
            tx = session.beginTransaction();
            Employee employee = session.get(Employee.class, id);
            if (employee != null) {
                session.delete(employee);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        } finally {
            session.close();
        }
    }
}
