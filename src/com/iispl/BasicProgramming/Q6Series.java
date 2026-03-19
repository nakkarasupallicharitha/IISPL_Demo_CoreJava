package com.iispl.BasicProgramming;

import java.util.Scanner;

public class Q6Series {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number");
		double sum=0;
		int n=sc.nextInt();
		for(int i=1;i<=n;i++) {
			int fact=1;
			//int num=i*i;
			for(int j=1;j<=i;j++) {
				fact=fact*j;
			}
			sum= sum+(double) i/fact;
		}
		System.out.println("sum of the series "+sum);

	}

}
