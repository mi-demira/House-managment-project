package org.example;

import jakarta.persistence.EntityManagerFactory;
import org.example.util.HibernateUtil;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        try {
            EntityManagerFactory emf =
                    HibernateUtil.getEntityManagerFactory();

            if (emf.isOpen()) {
                System.out.println("Hibernate connected successfully!");
            }

        } catch (Exception e) {
            System.out.println("Database connection failed!");
            e.printStackTrace();

        } finally {
            HibernateUtil.shutdown();
        }
    }
}