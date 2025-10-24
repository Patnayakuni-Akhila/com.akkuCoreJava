package com.akkuCoreJava.welcome;

import java.util.Scanner;

public class OperatorsDemo {
	public static void main(String[] args) {
		
		

		//&& tt-true tf-false ff-false || tt-true tf-true ff-false
		//boolOper();
		//incDec();
		//unaryOperators();
		//swap2();
		//swap1();
		//a+=b --> a=a+b
		//arthOpr();
		//maxOfTwo();
		//comparisonOper();
		//maxOfThree();
	} 

	private static void maxOfThree() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter first value :");
		int a=sc.nextInt();
		System.out.println("Enter second value :");
		int b=sc.nextInt();
		System.out.println("Enter third value :");
		int c=sc.nextInt();
		int high = (a>b)?a:b;
		int highest = (high>c)?high:c;
//		int highest = ((a>b)&&(a>c))?a:(b>c?b:c); //another possible way
		System.out.println("Highest num is:" +highest);
	}

	private static void maxOfTwo() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter first value :");
		int a=sc.nextInt();
		System.out.println("Enter second value :");
		int b=sc.nextInt();
		int high = (a>b)?a:b;
		System.out.println("Highest num is:" +high);
	}

	private static void comparisonOper() {
		int a =10;
		int b =20;
		
		boolean r1= (a==b);
		System.out.println(r1);
		boolean r2= (a!=b);
		System.out.println(r2);
		boolean r3= (a>b);
		System.out.println(r3);
		boolean r4= (a>=b);
		System.out.println(r4);
		boolean r5= (a<=b);
		System.out.println(r5);
		boolean r6= (a<b);
		System.out.println(r6);
	}

	private static void boolOper() {
		boolean b1 =true;
		boolean b2 =false;
		System.out.println(b1&&b2);
		System.out.println(b1||b2);
		System.out.println(!b2);
		System.out.println(!b1||b2);
	}

	private static void incDec() {
		int a = 10;
		System.out.println(++a);
		System.out.println(a++);
		System.out.println(a);
		System.out.println(--a);
		System.out.println(a--);
		System.out.println(a);
	}

	private static void unaryOperators() {
		int a = 10;
		a=a+1;
		a++; //unaryOperators
		a--;
		--a;
		++a;
		System.out.println(a);
	}

	private static void swap2() {
		//assignmentOperators
		int a = 10;
		int b = 20;
		System.out.println("a is :"+a);
		System.out.println("b is :"+b);
		a = a+b;
		b = a-b;
		a = a-b;
		System.out.println("Swaped now");
		System.out.println("a is :"+a);
		System.out.println("b is :"+b);
	}

	private static void swap1() {
		//assignmentOperators
		int a = 10;
		int b = 5;
		System.out.println("a is :"+a);
		System.out.println("b is :"+b);
		int c = a;
		a = b;
		b = c;
		System.out.println("Swaped now");
		System.out.println("a is :"+a);
		System.out.println("b is :"+b);
	}

	private static void arthOpr() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter an int:");
		int a = sc.nextInt();
		System.out.println("Enter an int:");
		int b = sc.nextInt();
		System.out.println("Addition" + " "+ (a+b));
		System.out.println("Subtraction" + " "+ (a-b));
		System.out.println("Divison" + " "+ (a/b));
		System.out.println("Multiplication" + " "+ (a*b));
		System.out.println("Remainder" + " "+ (a%b));
	}

}
