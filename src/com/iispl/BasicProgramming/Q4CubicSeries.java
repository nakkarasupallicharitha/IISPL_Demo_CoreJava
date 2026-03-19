package com.iispl.BasicProgramming;

import java.util.Scanner;

public class Q4CubicSeries {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number");
		int n=sc.nextInt();
		int sum=0;
		for(int i=0;i<=n;i++) {
			sum=sum+(i*i*i);
		}
		System.out.println("sum of the cubic series is "+sum);
		

	}

}
