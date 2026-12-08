package com.routeacademy.assignment_4;

import java.util.Scanner;
public class Assignment_4 {
    static Student[] students;
    static Scanner scanner;
    static int studentNumber =0;
    public static void main(String[] args) {
        
        scanner = new Scanner(System.in);

        do{
            System.out.println("Enter Number of Students:");
            studentNumber = scanner.nextInt();
            if(studentNumber<=0){
                System.out.println("Invalid input, number shall be bigger than 0");
                continue;
            }
            students= new Student[studentNumber];
            int id;
            for(int i =0; i < students.length; i++){
                boolean isUnique = false;
                do{
                    isUnique = true;
                    System.out.println("Enter Student Id:");
                    id = scanner.nextInt();
                    scanner.nextLine();
                    for(int j = 0; j < i; j++){
                        if(id == students[j].getId()){
                            System.out.println("Id should be unique");
                            isUnique = false;
                            break;
                        }
                    }
                }while(!isUnique);
                
                System.out.println("Enter Student Name:");
                String name = scanner.nextLine();
                
                double mathGrade = readGrade("Math");
                double scienceGrade = readGrade("Science");
                
                students[i]= new Student(id,name,mathGrade,scienceGrade);
            }
                
           
        }while(studentNumber<=0);
        
        showMenu();
    }
    
    public static void showMenu(){
        //menue section
        int userChoice;
        menu_loop:do{
                System.out.println("-------------------------");
                System.out.println("1.Display All.");
                System.out.println("2.Search By Id");
                System.out.println("3.Update Grades.");
                System.out.println("4.Highest Average.");
                System.out.println("5.Display Passed Students.");
                System.out.println("6.Pass/Fail totals.");
                System.out.println("7.Display highest to lowest average");
                System.out.println("0.Exit");
                userChoice=scanner.nextInt();
                scanner.nextLine();
                switch(userChoice){
                    case 1:
                        displayAll();
                        break;
                    case 2:
                        SearchById(getAndCheckUserId());
                        break;
                    case 3:
                        updateGrades(getAndCheckUserId());
                        break;
                    case 4:
                        displayHighestAverage();
                        break;
                    case 5:
                        DisplayPassedStudents();
                        break;
                    case 6:
                        DisplayPassFailTotals();
                        break;
                    case 7:
                        DisplayHighestToLowestAverage();
                        break;
                    case 0:
                        break menu_loop;
                    default:
                        System.out.println("Invalid input");
                }
            }while(true);
        
    }
    public static void displayAll(){
        int count = Student.getStudentCount();
        System.out.println("Registered student count is :"+count);
        for (int i =0; i < count; i ++){
            System.out.println("-------------------------");
            students[i].displayInfo();
        }
    }
    
    public static int getStudentIndexById(int id){
        for(int i =0; i < students.length;i++){
            if(id==students[i].getId()){
                return i;
            }
        }
        return -1;
    }
    public static void SearchById(int id){
        int index = getStudentIndexById(id);

        if(index >= 0)
            students[index].displayInfo();
        else
            System.out.println("Student not found.");
    }
    public static void updateGrades(int enteredId) {
        int index = getStudentIndexById(enteredId);
        if (index < 0) {
            System.out.println("Student not found.");
            return;
        }
        System.out.println("------Student." + students[index].getName() + "--------");
        students[index].setMathGrade(readGrade("Math"));
        students[index].setScienceGrade(readGrade("Science"));
    }
    public static int getAndCheckUserId(){
        int id;

        do{
            System.out.println("Enter student id:");
            id = scanner.nextInt();
            scanner.nextLine();

            if(id < 0){
                System.out.println("Id is not valid");
            }

        }while(id < 0);

        return id;
    }
    public static boolean validateGrade(double grade){
        if(grade<0||grade>100){
            System.out.println("Invalid Grade Entered!");
            return false;
        }
    return true;      
    }
    public static void displayHighestAverage(){
          Student best = students[0];
            for (int i = 1; i < students.length; i++) {
                if (students[i].getAverage() > best.getAverage()) {
                    best = students[i];
                }
            }
            best.displayInfo();
    }
    public static void DisplayPassedStudents(){
        boolean atLeastOneStudentPassedFlag = false;
        for(int i =0; i < studentNumber; i ++){
             if (students[i].getAverage() >=60){
                 students[i].displayInfo();
                 atLeastOneStudentPassedFlag = true;
             }
        }
        if(!atLeastOneStudentPassedFlag)
            System.out.println("No students passed");
    }
    public static void DisplayPassFailTotals(){
        int numberOfPassedStudents=0;
        for(int i =0; i < studentNumber; i ++){
            if(Student.PASSED.equals(students[i].getStatus()))
                numberOfPassedStudents++;
        }
        System.out.println("-------------------------");
        System.out.println("No of passed students are:"+numberOfPassedStudents);
        System.out.println("No of failed students are:"+(studentNumber - numberOfPassedStudents));

    }

   private static void DisplayHighestToLowestAverage() {

        double av[] = new double[studentNumber];
        int ids[] = new int[studentNumber];
        // Copy students' averages
        for (int i = 0; i < studentNumber; i++) {
            av[i] = students[i].getAverage();
            ids[i] = i;
        }

        // Sort from highest to lowest
        for (int i = 0; i < av.length - 1; i++) {
            for (int j = 0; j < av.length - 1 - i; j++) {

                if (av[j] < av[j + 1]) {
                    double temp = av[j];
                    av[j] = av[j + 1];
                    av[j + 1] = temp;
                    
                    int tmp = ids[j];
                    ids[j] = ids[j+1];
                    ids[j+1]=tmp;
                    
                }
            }
        }

        // Display sorted averages
        for (int i = 0; i < ids.length; i++) {
            students[ids[i]].displayInfo();
        }
    }
   public static double readGrade(String subject) {
    double grade;
    do {
        System.out.println("Enter " + subject + " grade:");
        grade = scanner.nextDouble();
    } while (!validateGrade(grade));
    return grade;
}
}

