package com.iispl.BasicProgramming;
import java.util.*;
public class Q15RemoveDuplicates {
    public static ArrayList<Integer> removeDuplicates(int[] arr) {
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            if (!list.contains(arr[i])) {
                list.add(arr[i]);
            }
        }

        return list;
    }

    public static void main(String[] args) {
        int[] arr = {1, 4, 2, 6, 1, 2};
        System.out.println("After removing the duplicates");
        System.out.println(removeDuplicates(arr));
    }
}

