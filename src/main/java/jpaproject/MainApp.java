package jpaproject;

import jakarta.persistence.*;

public class MainApp {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("studentPU");
        EntityManager em = emf.createEntityManager();

        // Start transaction
        em.getTransaction().begin();

        // Create students
        Student s1 = new Student("Susruthi", 90);
        Student s2 = new Student("Ravi", 85);

        // Persist students
        em.persist(s1);
        em.persist(s2);

        // Commit transaction
        em.getTransaction().commit();

        // Close resources
        em.close();
        emf.close();

        System.out.println("Students saved successfully!");
    }
}
