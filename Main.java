package com.jamal.audit;

import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.UUID;

public class Main {
    public static void main(String[] args) {
        try {
            // Create an employee (INSERT audit event).
            CurrentUser.set("jamal.khan");
            String employeeId = UUID.randomUUID().toString();
            try (Session session = HibernateUtil.getSessionFactory().openSession()) {
                Transaction tx = session.beginTransaction();
                session.persist(new Employee(employeeId, "Ayesha Khan", "ayesha@example.com", "IT"));
                tx.commit();
            }

            // Update the employee (UPDATE audit event).
            CurrentUser.set("admin");
            try (Session session = HibernateUtil.getSessionFactory().openSession()) {
                Transaction tx = session.beginTransaction();
                Employee employee = session.get(Employee.class, employeeId);
                employee.setDepartment("Analytics");
                tx.commit();
            }

            // Delete the employee (DELETE audit event).
            CurrentUser.set("admin");
            try (Session session = HibernateUtil.getSessionFactory().openSession()) {
                Transaction tx = session.beginTransaction();
                Employee employee = session.get(Employee.class, employeeId);
                session.remove(employee);
                tx.commit();
            }

            // Verify all audit entries.
            try (Session session = HibernateUtil.getSessionFactory().openSession()) {
                session.createQuery("from AuditLog order by timestamp", AuditLog.class)
                       .getResultList()
                       .forEach(log -> System.out.printf("%s | %s | %s | %s | %s%n",
                               log.getAction(), log.getEntityName(), log.getEntityId(),
                               log.getUsername(), log.getTimestamp()));
            }
        } finally {
            CurrentUser.clear();
            HibernateUtil.shutdown();
        }
    }
}
