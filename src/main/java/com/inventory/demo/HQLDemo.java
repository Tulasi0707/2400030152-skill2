package com.inventory.demo;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import com.inventory.entity.Product;
import com.inventory.util.HibernateUtil;
import com.inventory.loader.ProductDataLoader;

public class HQLDemo {

    public static void main(String[] args) {

        SessionFactory factory = HibernateUtil.getSessionFactory();
        Session session = factory.openSession();

        // Run once to insert sample data
        ProductDataLoader.loadSampleProducts(session);

        // HQL Queries
        sortProductsByPriceAscending(session);
        sortProductsByPriceDescending(session);
        sortProductsByQuantityDescending(session);

        getFirstThreeProducts(session);

        countTotalProducts(session);

        session.close();
        factory.close();
    }

    // Sort by price ASC
    public static void sortProductsByPriceAscending(Session session) {

        String hql = "FROM Product p ORDER BY p.price ASC";

        Query<Product> query = session.createQuery(hql, Product.class);

        List<Product> list = query.list();

        System.out.println("\nProducts Sorted By Price ASC");

        for (Product p : list) {
            System.out.println(p);
        }
    }

    // Sort by price DESC
    public static void sortProductsByPriceDescending(Session session) {

        String hql = "FROM Product p ORDER BY p.price DESC";

        Query<Product> query = session.createQuery(hql, Product.class);

        List<Product> list = query.list();

        System.out.println("\nProducts Sorted By Price DESC");

        for (Product p : list) {
            System.out.println(p);
        }
    }

    // Sort by quantity
    public static void sortProductsByQuantityDescending(Session session) {

        String hql = "FROM Product p ORDER BY p.quantity DESC";

        Query<Product> query = session.createQuery(hql, Product.class);

        List<Product> list = query.list();

        System.out.println("\nProducts Sorted By Quantity");

        for (Product p : list) {
            System.out.println(p.getName() + " - Qty: " + p.getQuantity());
        }
    }

    // Pagination
    public static void getFirstThreeProducts(Session session) {

        String hql = "FROM Product";

        Query<Product> query = session.createQuery(hql, Product.class);

        query.setFirstResult(0);
        query.setMaxResults(3);

        List<Product> list = query.list();

        System.out.println("\nFirst 3 Products");

        for (Product p : list) {
            System.out.println(p);
        }
    }

    // Aggregate count
    public static void countTotalProducts(Session session) {

        String hql = "SELECT COUNT(p) FROM Product p";

        Query<Long> query = session.createQuery(hql, Long.class);

        Long count = query.uniqueResult();

        System.out.println("\nTotal Products: " + count);
    }
}