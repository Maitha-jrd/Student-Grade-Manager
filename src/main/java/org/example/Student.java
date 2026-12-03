package org.example;

public class Student {
    private final int id;
    private String name;
    private double mathGrade, scienceGrade;
    private static int studentCount;

   public Student(int id, String name){
        this(id, name, 0.0, 0.0);
    }
    public Student(int id, String name, double mathGrade, double scienceGrade) {

       this.id = id;

        this.name = name;
        setMathGrade(mathGrade);
        setScienceGrade(scienceGrade);
        studentCount++;
    }
    public static int getStudentCount(){
       return studentCount;
    }

    public static boolean isValidGrade(double grade) {
       if (grade >= 0 && grade <= 100) {
           return true;
       }else return false;
    }


    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getMathGrade() {
        return mathGrade;
    }

    public double getScienceGrade() {
        return scienceGrade;
    }

    public void setMathGrade(double mathGrade) {
       if (isValidGrade(mathGrade)) {
        this.mathGrade = mathGrade;
       }
       else {
           System.out.println("Math grade must be between 0 and 100");

       }
    }
    public void setScienceGrade(double scienceGrade) {
       if (isValidGrade(scienceGrade)) {
       this.scienceGrade = scienceGrade;
       } else {
           System.out.println("Science grade must be between 0 and 100");

       }
    }
    public double getAverage(){
       return (mathGrade + scienceGrade) / 2.0;
    }
    public String getStatus(){
       return getAverage()>=60?"Pass":"Fail";
    }
    public void displayInfo() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Math Grade: " + mathGrade);
        System.out.println("Science Grade: " + scienceGrade);
        System.out.println("Average: " + getAverage());
        System.out.println("Status: " + getStatus());
    }
}
