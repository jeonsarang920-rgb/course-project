import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentManager manager =
                new StudentManager();

        manager.loadFromFile();

        while(true) {

            System.out.println("\n===== MENU =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Save File");
            System.out.println("6. Exit");

            try {

                System.out.print("Choice: ");
                int choice = sc.nextInt();

                switch(choice) {

                    case 1:

                        System.out.print("ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Name: ");
                        String name =
                                sc.nextLine();

                        System.out.print("Department: ");
                        String dept =
                                sc.nextLine();

                        System.out.print("GPA: ");
                        double gpa =
                                sc.nextDouble();

                        manager.addStudent(
                                new Student(id,
                                        name,
                                        dept,
                                        gpa));

                        System.out.println(
                                "Student Added.");

                        break;

                    case 2:

                        manager.displayStudents();
                        break;

                    case 3:

                        System.out.print(
                                "Enter ID: ");

                        Student s =
                                manager.searchStudent(
                                        sc.nextInt());

                        if(s != null)
                            s.displayInfo();
                        else
                            System.out.println(
                                    "Student Not Found.");

                        break;

                    case 4:

                        System.out.print(
                                "Enter ID: ");

                        manager.deleteStudent(
                                sc.nextInt());

                        break;

                    case 5:

                        manager.saveToFile();
                        break;

                    case 6:

                        manager.saveToFile();
                        System.out.println(
                                "Goodbye!");
                        System.exit(0);

                    default:

                        System.out.println(
                                "Invalid Choice.");
                }

            } catch(Exception e) {

                System.out.println(
                        "Invalid Input!");

                sc.nextLine();
            }
        }
    }
}