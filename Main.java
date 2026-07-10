import java.util.*;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Student> students = new ArrayList<>();

    static class Student {

        int id;
        String name;
        double marks;

        Student(int id, String name, double marks) {
            this.id = id;
            this.name = name;
            this.marks = marks;
        }

        String getGrade() {
            if (marks >= 90)
                return "A+";
            else if (marks >= 80)
                return "A";
            else if (marks >= 70)
                return "B";
            else if (marks >= 60)
                return "C";
            else if (marks >= 50)
                return "D";
            else
                return "F";
        }

        String getResult() {
            return marks >= 40 ? "PASS" : "FAIL";
        }

        public String toString() {
            return "\n---------------------------" +
                   "\nID        : " + id +
                   "\nName      : " + name +
                   "\nMarks     : " + marks +
                   "\nGrade     : " + getGrade() +
                   "\nResult    : " + getResult() +
                   "\n---------------------------";
        }
    }

    static void addStudent() {

        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();

        students.add(new Student(id, name, marks));

        System.out.println("\nStudent Added Successfully!");
    }

    static void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("No Students Found!");
            return;
        }

        for (Student s : students)
            System.out.println(s);
    }

    static void searchStudent() {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        for (Student s : students) {

            if (s.id == id) {

                System.out.println(s);
                return;
            }
        }

        System.out.println("Student Not Found!");
    }

    static void updateStudent() {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        for (Student s : students) {

            if (s.id == id) {

                System.out.print("Enter New Marks: ");
                s.marks = sc.nextDouble();

                System.out.println("Marks Updated Successfully!");

                return;
            }
        }

        System.out.println("Student Not Found!");
    }    static void deleteStudent() {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        for (int i = 0; i < students.size(); i++) {

            if (students.get(i).id == id) {

                students.remove(i);

                System.out.println("Student Deleted Successfully!");

                return;
            }
        }

        System.out.println("Student Not Found!");

    }

    static void highestMarks() {

        if (students.isEmpty()) {

            System.out.println("No Students Found!");

            return;
        }

        Student top = students.get(0);

        for (Student s : students) {

            if (s.marks > top.marks) {

                top = s;

            }
        }

        System.out.println("\n===== TOPPER =====");

        System.out.println(top);

    }

    static void lowestMarks() {

        if (students.isEmpty()) {

            System.out.println("No Students Found!");

            return;
        }

        Student low = students.get(0);

        for (Student s : students) {

            if (s.marks < low.marks) {

                low = s;

            }
        }

        System.out.println("\n===== LOWEST MARKS =====");

        System.out.println(low);

    }

    static void averageMarks() {

        if (students.isEmpty()) {

            System.out.println("No Students Found!");

            return;
        }

        double total = 0;

        for (Student s : students) {

            total += s.marks;

        }

        System.out.println("\nAverage Marks : " + (total / students.size()));

    }

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n=================================");
            System.out.println("   STUDENT GRADE TRACKER");
            System.out.println("=================================");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Highest Marks");
            System.out.println("7. Lowest Marks");
            System.out.println("8. Average Marks");
            System.out.println("9. Exit");

            System.out.print("\nEnter Choice : ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    displayStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateStudent();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 6:
                    highestMarks();
                    break;

                case 7:
                    lowestMarks();
                    break;

                case 8:
                    averageMarks();
                    break;

                case 9:
                    System.out.println("Thank You!");
                    return;

                default:
                    System.out.println("Invalid Choice!");

            }

        }

    }
}