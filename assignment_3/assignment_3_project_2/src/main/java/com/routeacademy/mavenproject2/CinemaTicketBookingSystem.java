package com.routeacademy.mavenproject2;

import java.util.Scanner;

public class CinemaTicketBookingSystem {
    static int MaxRows = 5;
    static int MaxColumns = 6;
    static int row = 0;  //row starts at 1 and in array will be 0
    static int column = 0;
    static int movieIndex = 0;
    static Scanner input = new Scanner(System.in);
    static String[] movieNames = {"Superman","Avatar","Minecraft","Inside Out","F1"};
    public static void main(String[] args) {
        
        
        int user_choice;
        char[][][] seats = new char[movieNames.length][MaxRows][MaxColumns]; 
        for(int i =0;i < movieNames.length; i++){
            for(int j=0;j<MaxRows;j++){
                for(int k=0;k<MaxColumns;k++){
                    seats[i][j][k]='O';
                }
            }
        }
        
        
        main_loop:do{
            System.out.println("1.Display Seats");
            System.out.println("2.Book Seat");
            System.out.println("3.Cancel Booking");
            System.out.println("4.Show all movies");
            System.out.println("5.Show number of available and booked seats");
            System.out.println("0.Exit");
            if (!input.hasNextInt()) {
                System.out.println("Please enter a valid number.");
                input.next();
                continue;
            }
            user_choice = input.nextInt();
            switch(user_choice){
                case 1:
                    System.out.println("-----Display Seats-----");

                    for(int i = 0; i < movieNames.length; i++){
                        System.out.println((i + 1) + ". " + movieNames[i]);
                    }

                    int selectedMovie = readInt("Choose Movie:") - 1;

                    if(selectedMovie < 0 || selectedMovie >= movieNames.length){
                        System.out.println("Invalid Movie.");
                        break;
                    }

                    System.out.println("Seats for " + movieNames[selectedMovie]);

                    for(int i = 0; i < MaxRows; i++){
                        for(int j = 0; j < MaxColumns; j++){
                            System.out.print(seats[selectedMovie][i][j] + " ");
                        }
                        System.out.println();
                    }

                    break;
                case 2:
                    System.out.println("-----Seat Booking-----");
                    if(seat_is_valid()){
                        if(seats[movieIndex][row][column]=='X')
                        System.out.println("Already Booked!");
                        else{
                            seats[movieIndex][row][column]='X';
                            System.out.println("Seat "+(row+1)+(column+1)+" is booked!");
                        }
                        
                    }                    
                    break;
                case 3:
                    System.out.println("-----Seat Canceling-----");
                    if(seat_is_valid()){
                        if(seats[movieIndex][row][column]!='X')
                            System.out.println("Already Free!");
                        else{
                            seats[movieIndex][row][column]='O';
                            System.out.println("Seat "+(row+1)+(column+1)+" is freed!");
                        }
                    }
                     break;
                case 4:
                    System.out.println("-----Movies List-----");
                    for(int i =0;i < movieNames.length; i++){
                        System.out.println(movieNames[i]);
                    }
                    break;
                case 5:
                    System.out.println("-----Free/Booked Seats count-----");
                    
                    for(int k=0;k<movieNames.length;k++){
                        int freeSeats = 0;
                        System.out.println("For Movie "+movieNames[k]);
                        for(int i =0;i < MaxRows; i++){
                            for(int j=0;j<MaxColumns;j++){
                                if(seats[k][i][j]=='O')
                                    freeSeats++;
                            }
                        }
                        int totalSeats = MaxRows*MaxColumns;
                        int bookedSeats = totalSeats - freeSeats;
                        if(((double)bookedSeats/totalSeats)>=.8)
                            System.out.println("Almost Full, Hurry up and book");
                        System.out.println("Number of free seats is "+freeSeats);
                        System.out.println("Number of booked seats is "+(bookedSeats));
                    }
                    
                    break;
                case 0:
                    System.out.println("Good bye");
                    break main_loop;
                default:
                    System.out.println("Invalid User Choice");
                    break;
            }
        }while(true);
    }
    public static boolean seat_is_valid(){
        for(int i=0; i < movieNames.length;i++){
            System.out.print((i+1)+"."+movieNames[i]+" ");
        }
        System.out.println("");
        movieIndex = readInt("Choose Movie:") - 1;
        if (movieIndex < 0 || movieIndex >= movieNames.length) {
            System.out.println("Invalid Movie.");
            return false;
        }
        int number = readInt("Enter Seat Number:");
        row = (number/10)-1;
        column = (number%10)-1;
        if(number < 11 || number > 56
        || number % 10 < 1
        || number % 10 > MaxColumns){
            System.out.println("Invalid Seat");
            return false;
        }else{
            return true;
        }
            
    }
    public static int readInt(String message) {
        System.out.println(message);

        while (!input.hasNextInt()) {
            System.out.println("Please enter a valid number.");
            input.next();
        }

        return input.nextInt();
    }
}
