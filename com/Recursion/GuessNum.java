package com.Recursion;
import java.util.Scanner;
public class GuessNum {
      public static void main(String[] args) {
    	  
    	             Scanner scn = new Scanner(System.in);
    	             
		System.out.println("Enter Your Name");
		      String name=scn.next();
		      int r=(int) (Math.random()*9)+1;
		       int score=0;
	 	for(int i=1;i<=3;i++) {
			System.out.println("Guess a number between(1 to 9)");
			int n=scn.nextInt();
			if(n==r) {
				score += 10;
				r=(int) (Math.random()*9)+1;
				
				
			}
		}
		
		    System.out.println("Your score is : " +score);
	}
}
