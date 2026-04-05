import java.util.*;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        List<Student> students = new ArrayList<>();
        List<Teacher> teachers = new ArrayList<>();

        School school = new School(teachers, students);

        while (true) {

            System.out.println("\n===== SCHOOL MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Add Teacher");
            System.out.println("4. View Teachers");
            System.out.println("5. Pay Student Fees");
            System.out.println("6. Pay Teacher Salary");
            System.out.println("7. View School Balance");
            System.out.println("8. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addStudent(school);
                    break;

                case 2:
                    viewStudents(school);
                    break;

                case 3:
                    addTeacher(school);
                    break;

                case 4:
                    viewTeachers(school);
                    break;

                case 5:
                    payFees(school);
                    break;

                case 6:
                    paySalary(school);
                    break;

                case 7:
                    System.out.println("Total Earned: " +
                            School.getTotalMoneyEarned());
                    System.out.println("Total Spent: " +
                            School.getTotalMoneySpent());
                    break;

                case 8:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    static void addStudent(School school) {

        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Grade: ");
        int grade = sc.nextInt();

        Student student = new Student(id, name, grade);
        school.addStudent(student);

        System.out.println("Student added successfully");
    }

    static void viewStudents(School school) {

        for (Student s : school.getStudents()) {
            System.out.println(s);
        }
    }

    static void addTeacher(School school) {

        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Salary: ");
        int salary = sc.nextInt();

        Teacher teacher = new Teacher(id, name, salary);
        school.addTeacher(teacher);

        System.out.println("Teacher added successfully");
    }

    static void viewTeachers(School school) {

        for (Teacher t : school.getTeachers()) {
            System.out.println(t);
        }
    }

    static void payFees(School school) {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        for (Student s : school.getStudents()) {

            if (s.getId() == id) {

                System.out.print("Enter amount: ");
                int amount = sc.nextInt();

                s.payFees(amount);

                System.out.println("Fees paid successfully");
                return;
            }
        }

        System.out.println("Student not found");
    }

    static void paySalary(School school) {

        System.out.print("Enter Teacher ID: ");
        int id = sc.nextInt();

        for (Teacher t : school.getTeachers()) {

            if (t.getId() == id) {

                t.receiveSalary(t.getSalary());

                System.out.println("Salary paid successfully");
                return;
            }
        }

        System.out.println("Teacher not found");
    }
}