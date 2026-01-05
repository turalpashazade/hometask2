package org.example;

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

        // ****************  Task 1    **************  //

//        Scanner a = new Scanner(System.in);
//        System.out.println("Enter a number:");
//        int num = a.nextInt();
//
//        if (num > 0){
//            System.out.println("Positive");
//        }
//        else if (num < 0){
//            System.out.println("Negative");
//        }
//        else {
//            System.out.println("Zero");
//        }

       // ****************  Task 2    **************  //

//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter a number between 1 and 7:");
//        int day = sc.nextInt();
//
//        switch (day) {
//            case 1:
//                System.out.println("Monday");
//                break;
//            case 2:
//                System.out.println("Tuesday");
//                break;
//            case 3:
//                System.out.println("Wednesday");
//                break;
//            case 4:
//                System.out.println("Thursday");
//                break;
//            case 5:
//                System.out.println("Friday");
//                break;
//            case 6:
//                System.out.println("Saturday");
//                break;
//            case 7:
//                System.out.println("Sunday");
//                break;
//            default:
//                System.out.println("You must add only 1-7 numbers");
//        }

        // ****************  Task 3    **************  //

//           Scanner a = new Scanner(System.in);
//        System.out.println("Enter a number:");
//
//        int number = a.nextInt();
//
//        for (int i = 1; i<= number; i += 2){
//                System.out.println(i);
//            }

    // ****************  Task 4    **************  //

//        Scanner input = new Scanner(System.in);
//        System.out.print("Ededi daxil edin: ");
//        int eded = input.nextInt();
//
//
//        int ilkEded = eded;
//        int tersEded = 0;
//
//        int n = eded;
//        while (n > 0) {
//            int qaliq = n % 10;
//            tersEded = (tersEded * 10) + qaliq;
//            n = n / 10;
//        }
//
//        if (ilkEded == tersEded) {
//            System.out.println("Bu eded polindromdur.");
//        }
//
//
//        boolean artandir = true;
//        boolean azalandir = true;
//
//        int kecmisReqem = eded % 10;
//        eded = eded / 10;
//
//        while (eded > 0) {
//            int indikiReqem = eded % 10;
//
//            if (indikiReqem >= kecmisReqem) {
//                artandir = false;
//            }
//            if (indikiReqem <= kecmisReqem) {
//                azalandir = false;
//            }
//
//            kecmisReqem = indikiReqem;
//            eded = eded / 10;
//        }
//
//        if (artandir) {
//            System.out.println("Reqemler artan siradadir.");
//        } else if (azalandir) {
//            System.out.println("Reqemler azalan siradadir.");
//        } else {
//            System.out.println("Reqemler ne artan, ne de azalan siradadir.");
//        }

        // ****************  Task 5    **************  //

//        Scanner b = new Scanner(System.in);
//        System.out.println("Enter age:");
//
//        int age = b.nextInt();
//        System.out.println("Enter gender(M or F):");
//
//        char gender = b.next().charAt(0);
//
//        if (age < 18){
//            System.out.println("Access denied");
//        }
//        else {
//            if (gender == 'M'){
//                System.out.println("Male access granted");
//            } else if (gender == 'F') {
//                System.out.println("Female access granted");
//                            }
//            else {
//                System.out.println("Invalid gender entered");
//            }
//        }

        // ****************  Task 6    **************  //

//        Scanner scanner = new Scanner(System.in);
//
//        System.out.print("How many Fibonacci numbers to print? ");
//        int n = scanner.nextInt();
//
//        if (n <= 0) {
//            System.out.println("Please enter a valid number");
//        } else {
//            int a = 0;
//            int b = 1;
//
//            for (int i = 1; i <= n; i++) {
//                System.out.print(a);
//
//                // cut ya tek yoxlaması
//                if (a % 2 == 0) {
//                    System.out.print(" (even)");
//                } else {
//                    System.out.print(" (odd)");
//                }
//
//                System.out.println();
//
//                int next = a + b;
//                a = b;
//                b = next;
//            }
//        }

        // ****************  Task 7    **************  //

//        Scanner scanner = new Scanner(System.in);
//
//        System.out.print("Enter a number: ");
//        int number = scanner.nextInt();
//
//        if (number < 0) {
//            System.out.println("Factorial does not exist for negative numbers");
//        } else {
//            int factorial = 1;
//
//            for (int i = 1; i <= number; i++) {
//                factorial = factorial * i; // herdefe vurma ucun
//            }
//
//            System.out.println("Factorial of " + number + " is: " + factorial);
//        }

        // ****************  Task 8   **************  //

//        Scanner scanner = new Scanner(System.in);
//
//        System.out.print("Enter a number: ");
//        int number = scanner.nextInt();
//
//        int temp = number;
//        int sum = 0;
//
//        while (temp > 0) {
//            int digit = temp % 10;  // son rəqəmi al
//            int fact = 1;
//
//            // faktorialı hesabla
//            for (int i = 1; i <= digit; i++) {
//                fact = fact * i;
//            }
//
//            sum = sum + fact;
//            temp = temp / 10; // növbəti rəqəm
//        }
//
//        if (sum == number) {
//            System.out.println(number + " is a Strong number ");
//        } else {
//            System.out.println(number + " is not a Strong number ");
//        }

        // ****************  Task 9   **************  //

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        int temp = number;
        int sum = 0;

        // Rəqəmlərin sayını tap
        int digits = 0;
        while (temp > 0) {
            digits++;
            temp = temp / 10;
        }

        temp = number; // yenidən istifadə üçün təmizləyirik

        while (temp > 0) {
            int digit = temp % 10;

            // digit ^ digits hesablamaq
            int power = 1;
            for (int i = 1; i <= digits; i++) {
                power = power * digit;
            }

            sum = sum + power;
            temp = temp / 10;
        }

        if (sum == number) {
            System.out.println(number + " is an Armstrong number ");
        } else {
            System.out.println(number + " is not an Armstrong number ");
        }

    }
}