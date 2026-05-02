package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration().configure().buildSessionFactory();
        Session session = factory.openSession();

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n==== PRODUCT MENU ====");
            System.out.println("1. Insert Product");
            System.out.println("2. Update Product");
            System.out.println("3. View All Products"); // LIST
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                // 🔹 INSERT
                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Description: ");
                    String desc = sc.nextLine();

                    System.out.print("Enter Status: ");
                    String status = sc.nextLine();

                    Product p = new Product(name, desc, new Date(), status);

                    session.beginTransaction();
                    session.save(p);
                    session.getTransaction().commit();

                    System.out.println("✅ Product Inserted with ID: " + p.getId());
                    break;

                // 🔹 UPDATE
                case 2:
                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    Product existing = session.get(Product.class, id);

                    if (existing != null) {
                        System.out.print("Enter New Name: ");
                        String newName = sc.nextLine();

                        System.out.print("Enter New Status: ");
                        String newStatus = sc.nextLine();

                        session.beginTransaction();

                        existing.setName(newName);
                        existing.setStatus(newStatus);

                        session.update(existing);

                        session.getTransaction().commit();

                        System.out.println("✅ Product Updated");
                    } else {
                        System.out.println("❌ Product Not Found");
                    }
                    break;

                // 🔹 LIST (VIEW ALL)
                case 3:
                    List<Product> list = session.createQuery("from Product", Product.class).list();

                    if (list.isEmpty()) {
                        System.out.println("⚠️ No Products Found");
                    } else {
                        System.out.println("\n--- PRODUCT LIST ---");
                        for (Product prod : list) {
                            System.out.println("ID: " + prod.getId());
                            System.out.println("Name: " + prod.getName());
                            System.out.println("Description: " + prod.getDescription());
                            System.out.println("Date: " + prod.getDate());
                            System.out.println("Status: " + prod.getStatus());
                            System.out.println("------------------------");
                        }
                    }
                    break;

                case 4:
                    session.close();
                    factory.close();
                    System.out.println("Exited");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}
