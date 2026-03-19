package com.iispl.BasicProgramming;
import java.util.Scanner;
public class Q5Series {
	public static double series() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number");
		int n=sc.nextInt();
		double sum=0;
		int power=1;
		int sign=1;
		for(int i=1;i<=n;i=i+2) {
			sum=sum+Math.pow(i, power) * sign;
			power++;
			sign=sign * (-1);
			}
		return sum;
	}	
	public static void main(String[] args) {
		System.out.println(series());
		}
	}


