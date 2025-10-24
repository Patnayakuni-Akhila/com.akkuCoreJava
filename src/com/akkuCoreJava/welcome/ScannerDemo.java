package com.akkuCoreJava.welcome;

import java.util.Scanner;

public class ScannerDemo {

	public static void main(String[] args) {
//		nextBuffer();
//		aboutNext(); 
//		schar();
//		dynamicallyCalled();		
//		staticallyCalled();
	}

	private static void nextBuffer() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter String :");
		String str1 = sc.next();
		//whenever u use 2 strings in next and nextLine concept you must use the below line to consume the buffer 
		sc.nextLine();// \n
		String str2 = sc.nextLine();
		System.out.println(str1+str2);
	}

	private static void aboutNext() {
		//next only takes upto 1st space
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter String :");
		String str1 = sc.next();
		System.out.println(str1);
	}

	private static void schar() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter String value :");
		String str = sc.nextLine();
		char c = str.charAt(0);
		System.out.println(c);
	}

	private static void dynamicallyCalled() {
		//dynamically called (user given data) alt+shift+r rename
		Scanner sc = new Scanner(System.in);
		System.out.println("a value is:");
		int a = sc.nextInt();
		System.out.println("b value is:");
		int b = sc.nextInt();
		int c = a+b;
		System.out.println("Result: " + c);
	}

	private static void staticallyCalled() {
		//Statically taken
		int a =10;
		int b =20;
		int c=a+b;
		System.out.println(c);
	}
}
