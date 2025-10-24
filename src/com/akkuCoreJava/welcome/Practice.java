package com.akkuCoreJava.welcome;

import java.util.Scanner;
/*
 * TC-running time of a program n(i/p)-n(o/p)
 * SC-n(i/p)-n^2(o/p)
 */
public class Practice {
	public static void main(String[] args) {
		//noOfDigit();
		//reverseNum();
		//System.out.println(); this breaks the current lines and goes next
		//starPattern();
		//starPattern1();
		//starPattern2();
		//starPattern3();
		//forReverse();
		//missingDigit();
		//missingNumberDynamic();
		//forEachMissingNumber();
	}


	private static void forEachMissingNumber() {
		int a[] = {1,9,8,2,3,7,6,4,10};
		int sod=55;
		int unknownSod=0;
		for(int i:a) {
			unknownSod=unknownSod+i;
		}
		System.out.println(unknownSod);
		System.out.println("Missing element is "+(sod-unknownSod));
	}


	private static void missingNumberDynamic() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter num :");
		int n = sc.nextInt();
		int a[] = {1,5,4,2};
		int sod=n*(n+1)/2;
		int unknownSod=0;
		for(int i=0;i<a.length;i++) {
			unknownSod=unknownSod+a[i];
		}
		System.out.println(unknownSod);
		int missingNumber =sod-unknownSod;
		System.out.println("Missing number "+missingNumber);
	}


	private static void missingDigit() {
		int a[] = {1,9,8,2,3,7,6,4,10};
		int sod=55;
		int unknownSod=0;
		for(int i=0;i<a.length;i++) { //we can take the length dynamically if we dont know the length of the array
			unknownSod=unknownSod+a[i];
		}
		System.out.println(unknownSod);
		int missingNumber =sod-unknownSod;
		System.out.println("Missing number "+missingNumber);
	}


	private static void forReverse() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter num:");
		int rev = 0;
		for(int num= sc.nextInt();num>0;num =num/10) {
			int rem = num%10;
			rev = rev*10+rem;
		}
		System.out.println(rev);
	}


	private static void starPattern3() {
		for(int i=1;i<=4;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		for(int i=1;i<=4;i++) {
			for(int j=3;j>=i;j--) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}
	

	private static void starPattern2() {
		for(int i=1;i<=4;i++) {
			
			for(int j=4;j>=i;j--) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}

	private static void starPattern1() {
		for(int i=1;i<=4;i++) {
			
			for(int j=1;j<=i;j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}

	private static void starPattern() {
		for(int i=1;i<=4;i++) {
			
			for(int j=1;j<=4;j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}

	private static void reverseNum() {
		int number =1234;
		int reverse =0;
		while(number>0) {
			int rem=number%10;
			reverse = reverse*10+rem;
			number=number/10;
		}
		System.out.println(reverse);
	}

	private static void noOfDigit() {
		//number of digits
		int z =0;
		for(int x=1000;x>0;x=x/10) {
			z++;
		}
		System.out.println(z); //in for
		
		int x =2345; //in while
		int y=0;
		while(x>0) {
			x=x/10;
			y++;
		}
		System.out.println(y);
	}
}
