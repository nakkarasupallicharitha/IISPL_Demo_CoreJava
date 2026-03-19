package com.iispl.BasicProgramming;

public class Q18FabonacciSeries {
    public static void main(String[] args){
    int number = 10; 
    int first= 0, second = 1;
    System.out.print("Fibonacci series: ");
    for(int i = 1; i <= number; i++){
        System.out.print(first + " ");
        int next = first + second;
        first = second;
        second = next;
	        }
	    }
	}


