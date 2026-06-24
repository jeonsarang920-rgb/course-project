class Student extends Person {

    private String department;
    private double gpa;

    public Student(int id, String name,
                   String department, double gpa) {

        super(id, name);
        this.department = department;
        this.gpa = gpa;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Department: " + department);
        System.out.println("GPA: " + gpa);
    }

    public int getId() {
        return id;
    }

    public String toFileString() {
        return id + "," + name + "," +
                department + "," + gpa;
    }
}
