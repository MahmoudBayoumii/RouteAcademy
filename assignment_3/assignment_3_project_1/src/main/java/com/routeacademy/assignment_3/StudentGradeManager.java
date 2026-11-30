package com.routeacademy.assignment_3;

import java.util.Arrays;
import java.util.Scanner;

/**
 * @author Mahmoud Bayoumi
 */
public class StudentGradeManager {
    public static void main(String[] args) {
        String[] students = new String[5];
        String[] subjects = new String[3];
        int[][] grades = new int[students.length][subjects.length];
        Scanner scanner = new Scanner(System.in);
        int user_choice;
        boolean all_filled = false;
        
        while(!all_filled){
            for(int k = 0; k< subjects.length; k++){
                System.out.print("Enter subject no."+(k+1)+" name:");
                subjects[k]=scanner.nextLine();
                System.out.println();
            }
            for(int i=0;i<students.length;i++){
                System.out.print("Enter student no."+(i+1)+" name:");
                students[i] = scanner.nextLine();
                for(int j=0;j<grades[i].length;j++){
                    System.out.print("Enter "+subjects[j]+" score:");
                    grades[i][j] = scanner.nextInt();
                    if(grades[i][j]<0||grades[i][j]>100){
                        System.out.println("Invalid score.");
                        j--;
                        continue;
                    }
                }
                scanner.nextLine();
            }
            all_filled=true;
        }
main_loop:do{
            System.out.println("1. Show All Studnts names");
            System.out.println("2. Show All Studnts grades in each subject.");
            System.out.println("3. Search student by name.");
            System.out.println("4. Count passed students.");
            System.out.println("0. Exit");
            user_choice = scanner.nextInt();
            scanner.nextLine();
            switch(user_choice){
                case 1:
                    for(int i=0;i<students.length;i++){
                        System.out.println(students[i]);}
                    break;
                case 2:
                    for(int i=0;i<grades.length;i++){
                        for(int j=0;j<grades[i].length;j++){
                            System.out.println(students[i]+" has a score of "+grades[i][j]+" in "+subjects[j]);
                        }
                    }
                    break;
                case 3:
                    System.out.println("Enter the student name:");
                    String name = scanner.nextLine();
                    boolean found = false;
                    for (int i = 0; i < students.length; i++) {
                        if (students[i].equalsIgnoreCase(name)) {
                            found = true;
                            int total = 0;
                            int highest = grades[i][0];
                            for (int j = 0; j < subjects.length; j++) {
                                    total += grades[i][j];
                                    if (grades[i][j] > highest) {
                                        highest = grades[i][j];
                                    }
                            } 
                            double average = (double) total / subjects.length;
                            System.out.println(students[i] + " average: " + average);
                            System.out.println("Highest grade: " + highest);
                            break;
                        }
                    }
                    
                    if(!found)
                       System.out.println("Student name you entered is not found");
                    break;
                case 4:
                    int passed = 0;
                    for(int i=0;i<grades.length;i++){
                        int av = 0;
                        char grade_letter;
                        for(int j=0;j<grades[i].length;j++){
                            av+=grades[i][j];
                        }

                         av = av/subjects.length;
                         if(av>=50)
                            passed++;
                        
                        if(av>=85)
                            grade_letter='A';
                        else if(av >=75 && av <85)
                            grade_letter='B';
                        else if(av >=65 && av < 75)
                            grade_letter='C';
                        else if(av >=50 && av < 65)
                            grade_letter='D';
                        else
                            grade_letter='F';
                       
                        
                        if(av>=50)
                            System.out.println("Student "+students[i]+" has passed with "+grade_letter);
                        else
                            System.out.println("Student "+students[i]+" has failed with "+grade_letter);
       
                    }
                    System.out.println("Number of passed students: "+passed);
                    break;
                case 0:
                    break main_loop;
                default:
                    System.out.println("Invalid Input");
                break;
            }
        }while(true);
        
        
    }
}
