package com.iispl.BasicProgramming;

public class Q17CountWords {
	public static void count() {
		String sentence = "This is an example sentence for counting words.";
        if (sentence.isEmpty()) {
            System.out.println("Number of words: 0");
        } else {
            String[] words = sentence.split(" ");
            System.out.println("Number of words: " + words.length);
        }
		
	}
	public static void main(String[] args) {
        count();
    }
}

