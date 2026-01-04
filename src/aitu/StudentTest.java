package aitu;
import java.util.Scanner;
import java.util.Random;

public class StudentTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();


        Student[] students = new Student[3];

        System.out.println("Enter first name and last name for 3 students:");


        for (int i = 0; i < students.length; i++) {
            String fname = sc.next();
            String lname = sc.next();
            students[i] = new Student(fname, lname);



            for (int j = 0; j < 5; j++) {
                double grade = 2.0 + (rand.nextDouble() * 2.0);
                students[i].addGrade(grade);
            }
        }



        System.out.println("\nID Firstname Lastname Email GPA");
        for (Student s : students) {
            System.out.println(s);
        }



        Group g = new Group("SE-2524");
        for(Student s : students) {
            g.addStudent(s);
        }
        System.out.println("\n" + g);
        g.printHallOfFame();
    }
}