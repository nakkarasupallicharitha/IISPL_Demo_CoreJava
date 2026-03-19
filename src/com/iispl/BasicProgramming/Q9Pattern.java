package com.iispl.BasicProgramming;

import java.util.Scanner;

public class Q9Pattern {
    public static void printSeries(int n) {
        for(int i = 1; i <= n; i++) {
            for(int j = 1; j <= i; j++) {
                System.out.print(j+" ");   
            }
            System.out.println();
        }       
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of lines:");
        int n = sc.nextInt();
        printSeries(n);
        sc.close();
	    }
	}


