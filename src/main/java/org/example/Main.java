package org.example;

import java.util.Scanner;


public class Main {
    static  Scanner input = new Scanner(System.in);

    private static void displayMenu() {
        System.out.println(
                        "1. Display All.\n"+
                        "2. Search by ID.\n"+
                        "3. Update grades.\n"+
                        "4. Highest average.\n"+
                        "5.  Display passed students.\n"+
                        "6. Pass/fail totals.\n"+
                        "0. Exit"
        );

    }
    public static int readInt() {
        while (true) {
            String line = input.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number");
            }
        }
    }
    private static double readGrade() {
        while (true) {
            try {
                double grade = Double.parseDouble(input.nextLine().trim());
                if (Student.isValidGrade(grade)) {
                    return grade;
                }
                System.out.println("The grade must be from 0 to 100.");
            } catch (NumberFormatException e) {
                System.out.println("invalid  number.");
            }
        }}
    public static void displayAll(Student[] students) {
        System.out.println("total Students= "+Student.getStudentCount());
        for(int i = 0; i < students.length; i++){
            students[i].displayInfo();
        }}
    public static void searchById(Student[] students){
            System.out.print("Enter ID: ");
            int id = readInt();

            for (Student s : students) {
                if (s.getId() == id) {
                    s.displayInfo();
                    return;
                }
            }
            System.out.println("Student not found.");
        }
    private static boolean isValidId(int id, Student[] students, int count) {
        if (id <= 0) {
            System.out.println("Student ID must be greater than 0");
            return false;
        }
        for (int j = 0; j < count; j++) {
            if (students[j].getId() == id) {
                System.out.println("ID already used.");
                return false;
            }
        }
        return true;
    }
    private static void updateGrades(Student[] students) {
        System.out.print("Enter ID: ");
        int id = readInt();
        for (Student s : students) {
            if (s.getId() == id) {
                System.out.print("New Math Grade: ");
                s.setMathGrade(readGrade());
                System.out.print("New Science Grade: ");
                s.setScienceGrade(readGrade());
                System.out.println("Grades updated.");
                return;
            }
        }
        System.out.println("Student not found.");

    }
    private static void highestAverage(Student[] students) {
        Student highest = students[0];

        for (Student s : students) {
            if (s.getAverage() > highest.getAverage()) {
                highest = s;
            }
        }
                highest.displayInfo();

    }
    private static void displayPassedStudents(Student[] students) {
        boolean found = false;
        for (Student s : students) {
            if (s.getAverage() >= 60) {
                s.displayInfo();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No students passed");
        }
    }
    private static void passAndFailTotals(Student[] students) {
        int passed = 0;
        int failed = 0;
        for (Student s : students) {
            if (s.getStatus().equals("Pass")) {
                passed++;
            } else {
                failed++;
            }
        }
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }
    public static void main(String[] args) {
        System.out.println("enter number of students");
         int studentNumber=readInt();
         while(studentNumber<=0){
             System.out.println("Invalid student number.");
             studentNumber=readInt();
         }

        Student[] students = new Student[studentNumber];
        for (int i = 0; i < studentNumber; i++) {
            int id;
            do {
                System.out.print("ID: ");
                id = readInt();
            } while (!isValidId(id, students,i));
            System.out.print("Name: ");
            String name = input.nextLine().trim();
            while (name.isEmpty()) {
                System.out.println("Invalid name.");
                name = input.nextLine().trim();
            }
            System.out.print("Math Grade: ");
            double mathGrade = readGrade();
            System.out.print("Science Grade: ");
            double scienceGrade = readGrade();
            students[i] = new Student(id, name, mathGrade, scienceGrade);
        }
        int choice;
        do {
            displayMenu();
            choice = readInt();

            switch (choice) {

                case 1: displayAll(students); break;
                case 2: searchById(students); break;
                case 3: updateGrades(students); break;
                case 4: highestAverage(students) ;break;
                case 5: displayPassedStudents(students); break;
                case 6: passAndFailTotals(students); break;
                case 0:
                    System.out.println("End the program "); break;
                default: System.out.println("Invalid option.");
            }
        } while (choice != 0);


    }


}
