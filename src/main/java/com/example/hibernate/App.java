package com.example.hibernate;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        // Create SessionFactory
        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")   // hibernate configuration
                .addAnnotatedClass(College.class) // mapped entity
                .buildSessionFactory();

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n========= MENU =========");
            System.out.println("1. Add College");
            System.out.println("2. Update College");
            System.out.println("3. Delete College");
            System.out.println("4. View Colleges");
            System.out.println("5. Search College");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();  // Consume newline

            Session session = null;

            switch(choice){
                case 1:
                    // Add College
                    System.out.println("Enter College Name:");
                    String name = sc.nextLine();
                    System.out.println("Enter College Location:");
                    String location = sc.nextLine();

                    session = factory.openSession();
                    session.beginTransaction();
                    College college = new College(name, location);
                    session.save(college);
                    session.getTransaction().commit();
                    session.close();
                    System.out.println("✅ College Added!");
                    break;

                case 2:
                    // Update College
                    System.out.println("Enter College ID to Update:");
                    int updateId = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter New College Name:");
                    String newName = sc.nextLine();
                    System.out.println("Enter New College Location:");
                    String newLocation = sc.nextLine();

                    session = factory.openSession();
                    session.beginTransaction();
                    college = session.get(College.class, updateId);
                    if (college != null) {
                        college.setName(newName);
                        college.setClocation(newLocation);
                        session.getTransaction().commit();
                        System.out.println("✅ College Updated!");
                    } else {
                        System.out.println("❌ College not found!");
                        session.getTransaction().rollback();
                    }
                    session.close();
                    break;

                case 3:
                    // Delete College
                    System.out.println("Enter College ID to Delete:");
                    int deleteId = sc.nextInt();

                    session = factory.openSession();
                    session.beginTransaction();
                    college = session.get(College.class, deleteId);
                    if (college != null) {
                        session.delete(college);
                        session.getTransaction().commit();
                        System.out.println("✅ College Deleted!");
                    } else {
                        System.out.println("❌ College not found!");
                        session.getTransaction().rollback();
                    }
                    session.close();
                    break;

                case 4:
                    // View Colleges
                    session = factory.openSession();
                    List<College> colleges = session.createQuery("from College", College.class).getResultList();
                    System.out.println("\nCID   CName       CLocation");
                    for (College c : colleges) {
                        System.out.println(c.getCid() + "    " + c.getName() + "    " + c.getClocation());
                    }
                    session.close();
                    break;

                case 5:
                    // Search College
                    System.out.println("Enter College Name to Search:");
                    String searchName = sc.nextLine();

                    session = factory.openSession();
                    List<College> searchResults = session.createQuery(
                            "from College where name like :name", College.class)
                            .setParameter("name", "%" + searchName + "%")
                            .getResultList();

                    if (searchResults.isEmpty()) {
                        System.out.println("❌ No College Found!");
                    } else {
                        for (College c : searchResults) {
                            System.out.println(c);
                        }
                    }
                    session.close();
                    break;

                case 0:
                    System.out.println("👋 Exiting program...");
                    break;

                default:
                    System.out.println("❌ Invalid choice! Please try again.");
            }
        } while (choice != 0);

        factory.close();
        sc.close();
    }
}
