package com.numberprogram;

public class ArmstrongNum {
	public static void main(String[] args) {
		int n = 153;
		int temp = n;
		int count = 0;
		while(n > 0) {
			count ++;
			n = n / 10;
		}
		
		n = temp;
		int sum = 0;
		
		while(n > 0) {
			int digit = n % 10;
			int prod = 1;
			for(int i = 1;i<=count;i++) {
				prod = prod * digit;
				
			}
			
			sum = sum + prod;
			n = n / 10;
		}
		if(sum == temp) {
			System.out.println("Armstrong Number");
		}
		
		else {
			System.out.println("Not an armstrong Number");
		}
	}

}
