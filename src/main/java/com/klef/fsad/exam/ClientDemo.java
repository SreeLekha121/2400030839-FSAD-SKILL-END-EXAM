package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        // Create SessionFactory
        SessionFactory factory = new Configuration().configure().buildSessionFactory();

        // Open Session
        Session session = factory.openSession();

        // Begin Transaction
        session.beginTransaction();

        // 🔹 I. INSERT OPERATION
        Product p = new Product("Laptop", "Dell i5", new Date(), "Available");
        session.save(p);

        System.out.println("Inserted Product ID: " + p.getId());

        // Commit insert
        session.getTransaction().commit();


        // 🔹 II. UPDATE OPERATION
        session.beginTransaction();

        Product existingProduct = session.get(Product.class, p.getId());

        if(existingProduct != null) {
            existingProduct.setName("Updated Laptop");
            existingProduct.setStatus("Out of Stock");

            session.update(existingProduct);
            System.out.println("Product Updated Successfully");
        }

        session.getTransaction().commit();

        // Close session
        session.close();
        factory.close();
    }
}