package aitu;

public class Group {
    private String title;
    private Student[] students;
    private int capacity;
    private int numberOfStudents;


    public Group() {
        this("SE-2401");
    }

    public Group(String title) {
        this.title = title;
        this.capacity = 4;
        this.students = new Student[capacity];
        this.numberOfStudents = 0;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public void addStudent(Student student) {
        if (numberOfStudents == capacity) {

            capacity *= 2;
            Student[] newArray = new Student[capacity];
            for (int i = 0; i < numberOfStudents; i++) {
                newArray[i] = students[i];
            }
            students = newArray;
        }
        students[numberOfStudents] = student;
        numberOfStudents++;
    }

    public double getAverageGpa() {
        if (numberOfStudents == 0) return 0.0;
        double sum = 0;
        for (int i = 0; i < numberOfStudents; i++) {
            sum += students[i].getGpa();
        }
        return sum / numberOfStudents;
    }

    public void printHallOfFame() {
        System.out.println("--- Hall of Fame (" + title + ") ---");
        for (int i = 0; i < numberOfStudents; i++) {
            if (students[i].isHonors()) {
                System.out.println(students[i].getFullName() + " - GPA: " + String.format("%.2f", students[i].getGpa()));
            }
        }
    }

    public boolean removeStudent(int id) {
        int index = -1;
        // Find student
        for (int i = 0; i < numberOfStudents; i++) {
            if (students[i].getId() == id) {
                index = i;
                break;
            }
        }

        if (index == -1) return false;


        for (int i = index; i < numberOfStudents - 1; i++) {
            students[i] = students[i + 1];
        }
        students[numberOfStudents - 1] = null;
        numberOfStudents--;
        return true;
    }

    @Override
    public String toString() {
        return "Group: " + title + ", Students: " + numberOfStudents + ", Avg GPA: " + String.format("%.2f", getAverageGpa());
    }
}