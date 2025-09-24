package com.pluralsight;

import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args) {
//        === Grade Calculator ===
//        Enter student name: Maria Rodriguez
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter First Student Name: ");
        String name1 = scanner.nextLine();
        System.out.print("Enter Second Student Name: ");
        String name2 = scanner.nextLine();

        System.out.print("Enter Third Student Name: ");
        String name3 = scanner.nextLine();

        System.out.println("First Student Name is: " + name1);
        System.out.println("Second Student Name is: "+ name2);
        System.out.println("Third Student Name is: " + name3);
        double test1 = scanner.nextDouble();
        double test2 = scanner.nextDouble();
        double test3 = scanner.nextDouble();

        double quiz1 = scanner.nextDouble();
        double quiz2 = scanner.nextDouble();
        double quiz3 = scanner.nextDouble();

        double homework1 = scanner.nextDouble();
        double homework2 = scanner.nextDouble();
        double homework3 = scanner.nextDouble();




//[After collecting all scores...]
//
//=== Grade Report for Maria Rodriguez ===
//
//        Category Averages:
//        Tests (40%): 88.5
//        Quizzes (30%): 92.3
//        Homework (30%): 95.8
//
//        Weighted Final Grade: 91.4
//        Letter Grade: A
//
//        Congratulations Maria! Your excellent performance across all categories
//        has earned you an A in the course. Keep up the outstanding work!



    }
}
