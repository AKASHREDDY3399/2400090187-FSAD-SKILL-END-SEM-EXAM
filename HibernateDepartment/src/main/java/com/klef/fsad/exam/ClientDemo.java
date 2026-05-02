package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo {

    // Build a shared SessionFactory (created once)
    private static SessionFactory buildSessionFactory() {
        return new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();
    }

    // ── I. Insert a new Department record ────────────────────────────────────
    public static void insertDepartment(SessionFactory factory) {
        Session session = factory.openSession();
        Transaction tx  = null;
        try {
            tx = session.beginTransaction();

            Department dept = new Department(
                    "Computer Science",
                    "Handles all CS-related academics and research",
                    new Date(),
                    "Active",
                    "Block A, Floor 2",
                    "Dr. Ravi Kumar"
            );

            session.save(dept);
            tx.commit();

            System.out.println("✔ Department inserted successfully! Generated ID = " + dept.getId());
            System.out.println("  Record: " + dept);

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.err.println("✘ Insert failed: " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    // ── II. Delete a Department record by ID ─────────────────────────────────
    public static void deleteDepartment(SessionFactory factory, int deptId) {
        Session session = factory.openSession();
        Transaction tx  = null;
        try {
            tx = session.beginTransaction();

            Department dept = session.get(Department.class, deptId);
            if (dept != null) {
                session.delete(dept);
                tx.commit();
                System.out.println("✔ Department with ID=" + deptId + " deleted successfully!");
            } else {
                System.out.println("✘ No Department found with ID=" + deptId);
                tx.rollback();
            }

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.err.println("✘ Delete failed: " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    // ── Main entry point ─────────────────────────────────────────────────────
    public static void main(String[] args) {
        SessionFactory factory = buildSessionFactory();

        System.out.println("=== Hibernate Department Operations ===\n");

        // I. Insert a new record
        System.out.println("--- I. Inserting Department ---");
        insertDepartment(factory);

        System.out.println();

        // II. Delete record by ID (deleting the first record, id=1)
        int idToDelete = 1;
        System.out.println("--- II. Deleting Department with ID=" + idToDelete + " ---");
        deleteDepartment(factory, idToDelete);

        factory.close();
        System.out.println("\n=== Operations Completed ===");
    }
}
