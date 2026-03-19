package com.iispl.BasicProgramming;

import java.util.Arrays;
import java.util.Scanner;

public class Q2Order {
	public static void sortNumbers(int[] arr) {
	Arrays.sort(arr);
		System.out.println("Ascending order "+Arrays.toString(arr));
		System.out.println("Descending order ");
		for(int i=arr.length-1;i>=0;i--) {
			System.out.println(arr[i]+" ");
		}
		
	}
	public static void main(String[] args) {
		int[] arr= {1,4,5,7,2,3,8};
		Scanner sc=new Scanner(System.in);
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
	}

	}


