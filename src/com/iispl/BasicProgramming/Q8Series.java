package com.iispl.BasicProgramming;
import java.util.Scanner;
public class Q8Series {
    public static double factorial(int n) {
        double fact = 1;
        for (int i = 1; i <= n; i++) {
            fact =fact * i;
        }
        return fact;
    }
    public static double calculateSum(int terms) {
        double sum = 0;
        for (int n = 1; n <= terms; n++) {
            double power = Math.pow(n, 2 * n);
            double fact = factorial(n);
            sum += n / (power + fact);
        }
        return sum;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of terms: ");
        int terms = sc.nextInt();
        double result = calculateSum(terms);
        System.out.println("Sum of the series: " + result);

	        sc.close();
	    }
	}

