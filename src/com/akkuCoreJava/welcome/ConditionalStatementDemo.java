package com.akkuCoreJava.welcome;

import java.util.Scanner;

public class ConditionalStatementDemo {
	public static void main(String[] args) {
		//switchString();
		//switchCaseInt();
		//elseIfLadder();
		//==-(adress comparison) .equals-(content comparison)
		//instagramHackWithSc();
		//ignoresCase();
		//objectEqualEqual()
		//objectEquals();
		//instagramHack();
		//evenOdd();
		//nestedIf();
	}

	private static void switchString() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter day ");
		String day = sc.nextLine();
		day=day.toUpperCase();
		switch(day) {
		case "SUNDAY" : {
			System.out.println("Sunday-Divakaraya Namaha");
			break;
		}
		case "MONDAY" : {
			System.out.println("Monday-Ome Namaha Shivaya");
			break;
		}
		case "TUESDAY" : {
			System.out.println("Tuesday-Jai sree anjaneyam");
			break;
		}
		case "WEDNESDAY" : {
			System.out.println("Wednesday-Saranam Ayyappa");
			break;
		}
		case "THURSDAY" : {
			System.out.println("Thursday-Jai Varalakshmi");
			break;
		}
		case "FRIDAY" : {
			System.out.println("Friday-Ome sree mathreya namaha");
			break;
		}
		case "SATURDAY" : {
			System.out.println("Saturday-Govinda");
			break;
		}
		default : {
			System.out.println("Sanatani");
		}
		}
	}

	private static void switchCaseInt() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter day ");
		int day = sc.nextInt();
		switch(day) {
		case 1 : {
			System.out.println("Sunday-Divakaraya Namaha");
			break;
		}
		case 2 : {
			System.out.println("Monday-Ome Namaha Shivaya");
			break;
		}
		case 3 : {
			System.out.println("Tuesday-Jai sree anjaneyam");
			break;
		}
		case 4 : {
			System.out.println("Wednesday-Saranam Ayyappa");
			break;
		}
		case 5 : {
			System.out.println("Thursday-Jai Varalakshmi");
			break;
		}
		case 6 : {
			System.out.println("Friday-Ome sree mathreya namaha");
			break;
		}
		case 7 : {
			System.out.println("Saturday-Govinda");
			break;
		}
		default : {
			System.out.println("Sanatani");
		}
		}
	}

	private static void elseIfLadder() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter marks ");
		int marks = sc.nextInt();
		if(marks>=90 && marks<=100) {
			System.out.println("A");
		} else if(marks>=75 && marks<90) {
			System.out.println("B");
		} else if(marks>=60 && marks<75) {
			System.out.println("C");
		} else {
			System.out.println("Fail");
		}
	}

	private static void nestedIf() {
		int a =10;
		if(a>5) {
			if(a>3) {
				System.out.println("hehe");
			}
			else {
				System.out.println("po");
			}
		}
	}

	private static void instagramHackWithSc() {
		String su1 = "nani";
		String sp1 = "1426";
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter username ");
		String su2 = sc.nextLine();
		System.out.println("Enter password ");
		String sp2 = sc.nextLine();
		
		if((su1.equals(su2)) && (sp1.equals(sp2))) {
			System.out.println("Hello nani,u have successfully logged in!");
		}
		else {
			System.out.println("Wrong Credentials");
		}
		System.out.println("Over");
	}

	private static void ignoresCase() {
		//if the value is same ,but differ in case sensitive ,even its true bcuz of equals ignore case
		String s1=new String("abc");
		String s2=new String("ABC");
		System.out.println(s1.equalsIgnoreCase(s2));
	}

	private static void objectEquals() {
		//return true
		String s1=new String("abc");
		String s2=new String("abc");
		System.out.println(s1.equals(s2));
	}

	private static void objectEqualEqual() {
		//return false ,eventhough the value was same but the matter is both are different objects that store in heap
		String s1=new String("abc");
		String s2=new String("abc");
		System.out.println(s1==s2);
	}

	private static void instagramHack() {
		Scanner sc = new Scanner(System.in);
		String su1 = "nani";
		String sp1 = "1426";
		
		String su2 = "nani";
		String sp2 = "1426";
		
		if((su1==su2) && (sp1==sp2)) {
			System.out.println("Hello nani,u have successfully logged in!");
		}
		else {
			System.out.println("Wrong Credentials");
		}
		System.out.println("Over");
	}

	private static void evenOdd() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter num: ");
		int a =sc.nextInt();
		if(a % 2 == 0) {
			System.out.println("Even");
		}
		else {
			System.out.println("Odd");
		}
		System.out.println("Ok");
	}
}
