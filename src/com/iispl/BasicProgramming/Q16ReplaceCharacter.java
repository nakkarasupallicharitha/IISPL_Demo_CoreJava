package com.iispl.BasicProgramming;

public class Q16ReplaceCharacter {
	public static void countAndReplace(String text,char oldChar,char newChar){
        int count=0;
        for(int i=0;i<text.length();i++){
            if(text.charAt(i)==oldChar) count++;
        }
        String replacedText=text.replace(oldChar,newChar);
        System.out.println("Original text:"+text);
        System.out.println("Number of '"+oldChar+"' :"+count);
        System.out.println("Text after replacement:"+replacedText);
    }
    public static void main(String[] args){
        countAndReplace("hello world, welcome to java programming",'o','x');
    }
}
