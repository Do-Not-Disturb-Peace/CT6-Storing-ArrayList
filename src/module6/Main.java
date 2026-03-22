package module6;

import java.util.ArrayList;

public class Main {

    public static void printStudents(ArrayList<Student> students) {

        System.out.printf("%-8s %-15s %-20s%n", "RollNo", "Name", "Address");

        for (Student s : students) {
            System.out.println(s);
        }
    }

    public static ArrayList<Student> createStudents() {

        ArrayList<Student> students = new ArrayList<Student>();

        students.add(new Student(1024, "S. Miller", "1422 N. 2nd St."));
        students.add(new Student(77, "D. Alvarez", "Unit 3B"));
        students.add(new Student(450, "T. Jackson", "Lot 12"));
        students.add(new Student(903, "R. Patel", "Dorm 118"));
        students.add(new Student(12, "K. Nguyen", "Apt 9C"));
        students.add(new Student(615, "L. Robinson", "Box 44"));
        students.add(new Student(208, "M. Torres", "Room 214"));
        students.add(new Student(332, "E. Walker", "Suite 5"));
        students.add(new Student(1500, "B. Carter", "Building 7"));
        students.add(new Student(19, "J. Lopez", "Rear House"));

        return students;
    }

    static void main(String[] args) {

        ArrayList<Student> students = createStudents();

        System.out.println("Original Student List");
        printStudents(students);

        SelectionSorter.selectionSort(students, new NameComparator());

        System.out.println("\nSorted By Name");
        printStudents(students);

        students = createStudents();

        SelectionSorter.selectionSort(students, new RollNoComparator());

        System.out.println("\nSorted By Roll Number");
        printStudents(students);
    }
}
