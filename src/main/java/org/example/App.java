package org.example;


import org.example.dao.AdharDAO;
import org.example.dao.OneToOneDAO;
import org.example.dao.StudentDAO;
import org.example.entity.AdharCard;
import org.example.entity.Student;

import java.util.Scanner;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        OneToOneDAO dao = new OneToOneDAO();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Insert");
            System.out.println("2.Add Course");
            System.out.println("3.Add Project");
            System.out.println("4.assignCourseToStudent");
            System.out.println("5.assignProjectToStudent()");
            System.out.println("6.Fetch");
            System.out.println("7.Update");
            System.out.println("8.Delete");
            System.out.println("19.Exit");
            System.out.println();

            int choice = sc.nextInt();

            //onetoone
            switch (choice) {

                case 1 : {
                    dao.addStudentWithAdhar();
                    System.out.println("Inserted successfully");
                    break;
                }

                case 2 : {
                    dao.addCourse();
                    System.out.println(" course successfully");
                    break;
                }

                case 3 : {
                    dao.addProject();
                    System.out.println("Project successfully");
                    break;
                }

                case 4 : {
                    dao.assignCourseToStudent();
                    System.out.println("assign course  successfully");
                    break;
                }
                case 5:{
                    dao.assignProjectToStudent();
                    System.out.println("assign project successfully");
                    break;
                }
                case 6:{
                    dao.getStudent();
                    System.out.println("Fetched successfully");
                    break;
                }
                case 7:{
                    dao.updateStudentName();
                    System.out.println("Updated successfully");
                    break;
                }
                case 8:{
                    dao.deleteStudent();
                    System.out.println("Deleted successfully");
                    break;
                }
                case 9:{
                    System.exit(0);
                }
            }
        }






    }
}
