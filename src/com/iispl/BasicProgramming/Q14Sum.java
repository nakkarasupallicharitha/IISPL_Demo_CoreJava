package com.iispl.BasicProgramming;

import java.util.Arrays;
public class Q14Sum {
 public static void findPairs(int[] arr, int target) {
	  System.out.println("Pairs with sum " + target + ":");
	  boolean found = false;
	  for (int i = 0; i < arr.length - 1; i++) {
	        for (int j = i + 1; j < arr.length; j++) {
	              if (arr[i] + arr[j] == target) {
	                  System.out.println(arr[i] + " + " + arr[j] + " = " + target);
	                  found = true;
	                }
	            }
	        }
	        if (!found) {
	            System.out.println("No pairs found.");
	        }
	    }
	    public static void main(String[] args) {
	        int[] numbers = {1, 2,2, 3, 5, 4, 6, 0, 8};
	        int targetSum = 8;
	        System.out.println("Array: " + Arrays.toString(numbers));
	        findPairs(numbers, targetSum);
		    }
		

	}


