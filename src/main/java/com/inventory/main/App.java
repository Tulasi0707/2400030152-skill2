package com.inventory.main;

import org.hibernate.Session;

import com.inventory.entity.Product;
import com.inventory.util.HibernateUtil;

public class App {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();

        Product p1 = new Product("Laptop", 72000.0, 10, "Gaming Laptop");
        Product p2 = new Product("Mouse", 1200.0, 50, "Wireless Mouse");

        session.save(p1);
        session.save(p2);

        session.getTransaction().commit();
        session.close();

        System.out.println("Products saved successfully");
    }
}