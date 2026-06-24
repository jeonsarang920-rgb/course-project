import java.util.ArrayList;
import java.io.*;

class StudentManager {

    ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student s) {
        students.add(s);
    }

    public void displayStudents() {

        if(students.isEmpty()) {
            System.out.println("No Students Found.");
            return;
        }

        for(Student s : students) {
            s.displayInfo();
            System.out.println("----------------");
        }
    }

    public Student searchStudent(int id) {

        for(Student s : students) {
            if(s.getId() == id) {
                return s;
            }
        }

        return null;
    }

    public void deleteStudent(int id) {

        Student s = searchStudent(id);

        if(s != null) {
            students.remove(s);
            System.out.println("Student Deleted.");
        }
        else {
            System.out.println("Student Not Found.");
        }
    }

    public void saveToFile() {

        try {

            PrintWriter pw =
                    new PrintWriter("students.txt");

            for(Student s : students) {
                pw.println(s.toFileString());
            }

            pw.close();

            System.out.println("Data Saved.");

        } catch(Exception e) {

            System.out.println("Error: "
                    + e.getMessage());
        }
    }

    public void loadFromFile() {

        try {

            File file = new File("students.txt");

            if(!file.exists()) {
                return;
            }

            BufferedReader br =
                    new BufferedReader(
                            new FileReader(file));

            String line;

            while((line = br.readLine()) != null) {

                String[] data = line.split(",");

                int id =
                        Integer.parseInt(data[0]);

                String name = data[1];

                String department = data[2];

                double gpa =
                        Double.parseDouble(data[3]);

                students.add(
                        new Student(id,
                                name,
                                department,
                                gpa));
            }

            br.close();

        } catch(Exception e) {

            System.out.println("Load Error: "
                    + e.getMessage());
        }
    }
}

