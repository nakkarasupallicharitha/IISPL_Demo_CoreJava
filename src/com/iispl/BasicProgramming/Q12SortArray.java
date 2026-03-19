package com.iispl.BasicProgramming;

import java.util.Arrays;

public class Q12SortArray {
	public static void sortAscending(int[] array) {
		Arrays.sort(array);
		System.out.print("Ascending order is ");
		System.out.println(Arrays.toString(array));
	}
	public static void sortDescending(int[] array) {
		Arrays.sort(array);
		System.out.print("descending order is [");
		for(int i=array.length-1;i>=0;i--) {
			System.out.print(array[i]);
			if(i !=0) {
				System.out.print(", ");
			}
			
		}
		System.out.println("]");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] numbers= {1,5,3,8,9,2,3};
		sortAscending(numbers);
		sortDescending(numbers);

	}

}
