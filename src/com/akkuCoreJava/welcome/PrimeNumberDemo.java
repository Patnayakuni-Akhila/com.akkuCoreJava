package com.akkuCoreJava.welcome;

import java.util.Scanner;

public class PrimeNumberDemo {
	public static void main(String[] args) {
		/***
		 * 1st case - 1 to x factorCount ==2
		 * 2nd case - 2 to x factorCount ==1
		 * 3rd case - 2 to x-1 factorCount ==0
		 * 4th case - 2 t0 x/2 factorCount ==0
		 * 5th case - sqrt(x)
		 */
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter num");
		int num=sc.nextInt();
		int factorCount =0;
		for(int i=1;i<=num;i++) {
			if(num%i==0) {
				factorCount++;
			}
		}
		if(factorCount ==2) {
			System.out.println("Prime");
		} else {
			System.out.println("Not prime");
		}
	}
}
