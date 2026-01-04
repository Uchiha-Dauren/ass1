import geometry.*;
import aitu.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("Барлық кластар жұмыс істеп тұр!");


        Point p = new Point(5, 5);
        System.out.println("Point created: " + p.toString());

        Circle c = new Circle(0, 0, 10);
        System.out.println("Circle area: " + c.getArea());


        Student s = new Student("Test", "Student");
        System.out.println("Student created: " + s.getFullName());

        System.out.println("\nНегізгі тексеру бітті. Нақты тапсырмаларды тексеру үшін");
        System.out.println("PointTest, StudentTest сияқты жеке файлдарды іске қосыңыз (Run).");
    }
}