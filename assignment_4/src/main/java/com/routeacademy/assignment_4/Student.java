package com.routeacademy.assignment_4;

public class Student{
    public final static String PASSED="Pass";
    public final static String FAILED="Fail";
    private final int id;
    private String name;
    private double mathGrade,scienceGrade;
    private static int studentCount;
        
    Student(int id, String name){
        this(id,name,0.0,0.0);
    }
    Student(int id, String name, double mathGrade, double scienceGrade){
        this.id = id;
        this.name = name;
        setScienceGrade(scienceGrade);
        setMathGrade(mathGrade);
        studentCount++;
    }

    public int getId() {
        return id;
    }

    
    
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    
   

    public double getMathGrade() {
        return mathGrade;
    }

    public void setMathGrade(double mathGrade) {
        if(Double.isNaN(mathGrade) || mathGrade > 100 || mathGrade < 0)
            System.out.println("Invalid value");
        else
            this.mathGrade = mathGrade;
    }

    public double getScienceGrade() {
        return scienceGrade;
    }

    public void setScienceGrade(double scienceGrade) {
        if(Double.isNaN(scienceGrade) ||scienceGrade>100||scienceGrade<0)
            System.out.println("Invalid value");
        else
            this.scienceGrade = scienceGrade;
    }
    
    public double getAverage(){
        return (this.scienceGrade+this.mathGrade)/2;
    }
    
    public String getStatus(){
        if(getAverage()>=60.0)
            return PASSED;
        else
            return FAILED;
    }
    public void displayInfo(){
        System.out.println("------------------------------------");
        System.out.println("ID------------"+this.id);
        System.out.println("Name----------"+this.name);
        System.out.println("Math Grade----"+getMathGrade());
        System.out.println("Science Grade-"+getScienceGrade());
        System.out.println("Average-------"+getAverage());
        System.out.println("Status--------"+getStatus());
    }
    public static int getStudentCount(){
        return studentCount;
    }
}