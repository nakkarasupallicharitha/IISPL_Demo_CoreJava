package com.iispl.BasicProgramming;

import java.util.Scanner;

public class Q7Series {
 public static double printSeries(int number) {
	int sum=0;
	for(int i=0;i<number;i++){
		int square=i*i;
		int factorial=1;
		for(int j=0;j<square;j++) {
			factorial=factorial*i;
		}
		sum=sum+i/factorial;
	}
	return sum;	
}
 public static void main(String[] args) {
	// TODO Auto-generated method stub
	 Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of terms:");
        int n = sc.nextInt();

        System.out.println("Sum = " + printSeries(n));

        sc.close();

}

}
