package org.example;

public class App {

    public String getGreeting() {
        return "Welcome to Student Management App!";
    }

    public static void main(String[] args) {

        App app = new App();

        System.out.println("================================");
        System.out.println("     STUDENT MANAGEMENT APP");
        System.out.println("================================");

        String name = "Thanirika";
        String department = "Computer Science";
        int year = 3;
        double cgpa = 8.20;

        System.out.println("Student Name : " + name);
        System.out.println("Department   : " + department);
        System.out.println("Year         : " + year);
        System.out.println("CGPA         : " + cgpa);

        System.out.println(app.getGreeting());

        System.out.println("================================");
        System.out.println("Application executed successfully!");
    }
}
