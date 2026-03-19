package com.iispl.BasicProgramming;

import java.util.Scanner;

public class Q3Series {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);//read the input from user
		System.out.println("enter the number");
		int n=sc.nextInt();
		int sum=0;//intialize sum to zero 
		int sign=1;//intialize sign to be 1
		for(int i=1;i<=n;i=i+2) {//to read only odd numbers
			sum=sum+(sign * i);//to get the series 1,3,5,7...n like adds and subtracts the number
			sign=sign * (-1);//changing the sign
		}
		System.out.println("sum of the series is "+sum);

	}

}
