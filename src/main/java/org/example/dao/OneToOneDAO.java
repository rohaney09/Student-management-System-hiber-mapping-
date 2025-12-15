package org.example.dao;

import org.example.entity.AdharCard;
import org.example.entity.Course;
import org.example.entity.Project;
import org.example.entity.Student;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;
import java.util.Scanner;

public class OneToOneDAO {
    Scanner sc;

    public OneToOneDAO() {
        sc = new Scanner(System.in);
    }

    public void addStudentWithAdhar() {
        Session session = mySessionFactory.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Student s = new Student();

        System.out.println("id:");
        s.setId(sc.nextInt());
        System.out.println("Name:");
        s.setName(sc.next());
        System.out.println("Age:");
        s.setAge(sc.nextInt());

        AdharCard a = new AdharCard();
        System.out.println("Adhar Num:");
        a.setAdharno(sc.nextInt());
        System.out.println("DOB");
        a.setDob(sc.nextInt());

        s.setAdhar(a);
        a.setStudent(s);

        session.persist(s);

        tx.commit();
        session.close();
    }

    public void addCourse() {
        Session session = mySessionFactory.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Course c = new Course();
        System.out.println("Course:(BCA, MCA, Btech)");
        c.setCourseName(sc.next());

        session.persist(c);

        tx.commit();
        session.close();
    }

    public void addProject() {
        Session session = mySessionFactory.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Project p = new Project();
        System.out.println("Projct Name:");
        p.setProjectname(sc.next());

        session.persist(p);

        tx.commit();
        session.close();
    }

    public void assignCourseToStudent() {
        Session session = mySessionFactory.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        System.out.println("Enter Student ID:");
        Student s = session.get(Student.class, sc.nextInt());

        System.out.println("Enter Course ID:");
        Course c = session.get(Course.class, sc.nextInt());

        s.setCourse(c);
        c.getStudent().add(s);

        tx.commit();
        session.close();
    }

    public void assignProjectToStudent() {
        Session session = mySessionFactory.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        System.out.println("Enter Student ID:");
        Student s = session.get(Student.class, sc.nextInt());

        System.out.println("Enter Project ID:");
        Project p = session.get(Project.class, sc.nextInt());

        s.getProjects().add(p);
        p.getStudent().add(s);

        tx.commit();
        session.close();
    }

        public void getStudent() {

        Session session = mySessionFactory.getSessionFactory().openSession();

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Student ID:");
        int sid = sc.nextInt();

        Student st = session.get(Student.class, sid);

        if (st != null) {
            System.out.println("Name: " + st.getName());
            System.out.println("Age: " + st.getAge());

            if (st.getAdhar() != null) {
                System.out.println("Adhar No: " + st.getAdhar().getAdharno());
            } else {
                System.out.println("No Adhar linked");
            }
            if (st.getCourse() != null) {
                    System.out.println("Course: " + st.getCourse().getCourseName());
            } else {
                System.out.println("No Course Selected");
            }
            if (st.getProjects() != null) {
                for (Project p : st.getProjects()) {
                    System.out.println("Project: " + p.getProjectname());
                }
            } else {
                System.out.println("No Project assign");
            }
        } else {
            System.out.println("Student not found");
        }

        session.close();
    }


    public void updateStudentName() {
        Session session = mySessionFactory.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Student ID:");
        int sid = sc.nextInt();

        Student st = session.get(Student.class, sid);

        if (st != null) {
            System.out.println("Enter new Name:");
            st.setName(sc.next());
            System.out.println("Enter new Age:");
            st.setAge(sc.nextInt());

            System.out.println("Enter new Adhar Number:");
            st.getAdhar().setAdharno(sc.nextInt());
            System.out.println("Enter new DOB:");
            st.getAdhar().setDob(sc.nextInt());


                System.out.println("Enter new Course Name:");
                st.getCourse().setCourseName(sc.next());

            for (Project p : st.getProjects()) {
                    System.out.println("Enter new Project Name:");
                    p.setProjectname(sc.next());
            }
        }

        tx.commit();
        session.close();
    }


    public void deleteStudent() {
        Session session = mySessionFactory.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Student ID:");
        int sid = sc.nextInt();

        Student st = session.get(Student.class, sid);
        if (st != null) {
            session.remove(st);
        }

        tx.commit();
        session.close();
    }

}


































//    // CREATE
//    public void saveStudentWithAdhar() {
//
//        Session session = mySessionFactory.getSessionFactory().openSession();
//        Transaction tx = session.beginTransaction();
//
//        Student s = new Student();
//        Scanner  sc = new Scanner(System.in);
//        System.out.println("Enter Student ID");
//        s.setId(sc.nextInt());
//        System.out.println("Enter Student Name");
//        s.setName(sc.next());
//        System.out.println("Enter Student AGE");
//        s.setAge(sc.nextInt());
//
//
//        AdharCard a = new AdharCard();
//        System.out.println("Enter Student Adhar Card Number");
//        a.setAdharno(sc.nextInt());
//        System.out.println("Enter Student DOB");
//        a.setDob(sc.nextInt());
//
//
//        Course c = new Course();
//        System.out.println("Enter Course Name:");
//        c.setCourseName(sc.next());
//
//
//        Project p = new Project();
//        System.out.println("Enter Project Name:");
//        p.setProjectname(sc.next());
//
//
//        a.setStudent(s);
//        s.setAdhar(a);
//
//        c.setStudent(s);
//        s.getCourse().add(c);
//
//        s.getProjects().add(p);
//        p.getStudent().add(s);
//
//
//
//        session.persist(s);
//        tx.commit();
//        session.close();
//    }
//
//    // READ
//    public void getStudent() {
//
//        Session session = mySessionFactory.getSessionFactory().openSession();
//
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter Student ID:");
//        int sid = sc.nextInt();
//
//        Student st = session.get(Student.class, sid);
//
//        if (st != null) {
//            System.out.println("Name: " + st.getName());
//            System.out.println("Age: " + st.getAge());
//
//            if (st.getAdhar() != null) {
//                System.out.println("Adhar No: " + st.getAdhar().getAdharno());
//            } else {
//                System.out.println("No Adhar linked");
//            }
//            if (st.getCourse() != null) {
//                for (Course c : st.getCourse()) {
//                    System.out.println("Course: " + c.getCourseName());
//                }
//            } else {
//                System.out.println("No Course Selected");
//            }
//            if (st.getProjects() != null) {
//                for (Project p : st.getProjects()) {
//                    System.out.println("Project: " + p.getProjectname());
//                }
//            } else {
//                System.out.println("No Project assign");
//            }
//        } else {
//            System.out.println("Student not found");
//        }
//
//        session.close();
//    }
//
//
//    // UPDATE
//    public void updateStudentName() {
//        Session session = mySessionFactory.getSessionFactory().openSession();
//        Transaction tx = session.beginTransaction();
//
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter Student ID:");
//        int sid = sc.nextInt();
//
//        Student st = session.get(Student.class, sid);
//
//        if (st != null) {
//            System.out.println("Enter new Name:");
//            st.setName(sc.next());
//            System.out.println("Enter new Age:");
//            st.setAge(sc.nextInt());
//
//            System.out.println("Enter new Adhar Number:");
//            st.getAdhar().setAdharno(sc.nextInt());
//            System.out.println("Enter new DOB:");
//            st.getAdhar().setDob(sc.nextInt());
//
//            for(Course c : st.getCourse()) {
//                System.out.println("Enter new Course Name:");
//                c.setCourseName(sc.next());
//            }
//
//            for (Project p : st.getProjects()) {
//                    System.out.println("Enter new Project Name:");
//                    p.setProjectname(sc.next());
//            }
//        }
//
//        tx.commit();
//        session.close();
//    }
//
//    // DELETE
//    public void deleteStudent() {
//        Session session = mySessionFactory.getSessionFactory().openSession();
//        Transaction tx = session.beginTransaction();
//
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter Student ID:");
//        int sid = sc.nextInt();
//
//        Student st = session.get(Student.class, sid);
//        if (st != null) {
//            session.remove(st); // cascade deletes adhar
//        }
//
//        tx.commit();
//        session.close();



