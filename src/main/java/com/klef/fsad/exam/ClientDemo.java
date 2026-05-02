package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.time.LocalDate;
import java.util.List;

public class ClientDemo {

    // Build SessionFactory once (expensive resource)
    private static final SessionFactory sessionFactory =
            new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();

    // -------------------------------------------------------------------------
    // I. INSERT records using persistent objects
    // -------------------------------------------------------------------------
    public static void insertShipments() {
        Session session = sessionFactory.openSession();
        Transaction tx  = session.beginTransaction();

        Shipment s1 = new Shipment("Express Parcel",  LocalDate.of(2025, 1, 10),
                                   "In Transit",  "Delhi",   "Mumbai",  12.5);
        Shipment s2 = new Shipment("Fragile Goods",   LocalDate.of(2025, 1, 12),
                                   "Delivered",   "Chennai", "Kolkata", 5.0);
        Shipment s3 = new Shipment("Bulk Cargo",      LocalDate.of(2025, 1, 15),
                                   "Pending",     "Pune",    "Hyderabad", 200.0);
        Shipment s4 = new Shipment("Cold Storage",    LocalDate.of(2025, 1, 18),
                                   "In Transit",  "Jaipur",  "Ahmedabad", 30.0);
        Shipment s5 = new Shipment("Overnight Bag",   LocalDate.of(2025, 1, 20),
                                   "Delivered",   "Lucknow", "Bhopal",  2.3);

        session.save(s1);
        session.save(s2);
        session.save(s3);
        session.save(s4);
        session.save(s5);

        tx.commit();
        session.close();
        System.out.println("✔ 5 Shipment records inserted successfully.");
    }

    // -------------------------------------------------------------------------
    // II. DELETE record by ID using HQL with named parameter
    // -------------------------------------------------------------------------
    public static void deleteShipmentById(int shipmentId) {
        Session session = sessionFactory.openSession();
        Transaction tx  = session.beginTransaction();

        String hql = "DELETE FROM Shipment WHERE id = :shipmentId";
        Query<?> query = session.createQuery(hql);
        query.setParameter("shipmentId", shipmentId);
        int rowsAffected = query.executeUpdate();

        tx.commit();
        session.close();

        if (rowsAffected > 0)
            System.out.println("✔ Shipment with ID " + shipmentId + " deleted successfully.");
        else
            System.out.println("✘ No Shipment found with ID " + shipmentId + ".");
    }

    // -------------------------------------------------------------------------
    // Utility: Display all shipments using HQL SELECT
    // -------------------------------------------------------------------------
    public static void displayAllShipments() {
        Session session = sessionFactory.openSession();

        List<Shipment> list = session.createQuery(
                "FROM Shipment ORDER BY id", Shipment.class).list();

        System.out.println("\n--- All Shipments ---");
        if (list.isEmpty()) {
            System.out.println("No records found.");
        } else {
            list.forEach(System.out::println);
        }
        session.close();
    }

    // -------------------------------------------------------------------------
    // Main
    // -------------------------------------------------------------------------
    public static void main(String[] args) {

        System.out.println("=== I. Inserting Shipment Records ===");
        insertShipments();
        displayAllShipments();

        System.out.println("\n=== II. Deleting Shipment with ID = 3 ===");
        deleteShipmentById(3);
        displayAllShipments();

        sessionFactory.close();
    }
}
