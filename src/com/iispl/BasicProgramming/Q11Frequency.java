package com.iispl.BasicProgramming;
import java.util.Scanner;

public class Q11Frequency {
	public static int[] getInput() {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the size");
		int number=sc.nextInt();
		
		int[] array=new int[number];
		System.out.println("Enter the numbers:");
		for(int i=0;i<number;i++) {
			array[i]=sc.nextInt();
		}
		return array;
	
	}
	public static void countFrequency(int[] array) {
		int n=array.length;
		boolean[] visited=new boolean[n];
		for(int i=0;i<n;i++) {
			if(visited[i]==true) 
				continue;
		int count=1;
		for(int j=i+1;j<n;j++) {
			if(array[i]==array[j]) {
				count++;
				visited[j]=true;
			}
		}
		System.out.println(array[i]+" occurs "+count+" times ");
			
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] result=getInput();
		countFrequency(result);

	}

}
