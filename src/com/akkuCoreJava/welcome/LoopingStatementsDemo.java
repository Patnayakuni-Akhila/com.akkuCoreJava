package com.akkuCoreJava.welcome;


/***Loops 3 rules
1.)Initialize the index
2.)Test the condition
3.)Update the index***/
/***continue-skips the current iteration***/
/***break-breaks the loop***/
/*** While is a entry controlled loop,min iteration count is 0***/
/*** Do While is a exit controlled loop,,min iteration count is 1***/


public class LoopingStatementsDemo {
	public static void main(String[] args) {
		//fofor();
		//doWhileEven();
		//doWhileExample();
		//whileDemo();
		//evenWhileIf();
		//oddWhileIf();
		//numberOfDigits();
		//sumOfDigits();
		//optimizedSod();
		//forNatural();
		//all3Loops();
		
}

	private static void fofor() {
		for(int i =1;i<=5;i++) {
			System.out.println("inside"+i);
			for(int j =1;j<=i;j++) {
				System.out.println("outside"+j);
			}
		}
	}

	private static void all3Loops() {
		System.out.println("Using for");
		for(int i =1;i<=10;i++) {
			System.out.println(i);
		}
		System.out.println("Using while");
		int j =1;
		while(j<=10) {
			System.out.println(j);
			j++;
		}
		System.out.println("Using do while");
		int k = 1;
		do {
			System.out.println(k);
			k++;
		} while(k<=10);
	}

	private static void forNatural() {
		for(int i =1;i<=10;i++) {
			System.out.println(i);
		}
	}

	private static void doWhileEven() {
		int i = 1;
		do {
			if(i%2==0) {
				System.out.println(i);
			}
			i++;
		}while (i<=10);
	}

	private static void doWhileExample() {
		int i =1;
		do {
			System.out.println(i);
			i++;
		} while(i<=5);
	}

	private static void optimizedSod() {
		//when we divide with 9 ,if it equals to zero then sum is 9,else the sum is the remainder.
		int i =123234567;
		int res =(i%9==0?9:i%9); //O(1)-constant time complexity(however ip changes but no op changes) O(n)
		System.out.println(res);
	}

	private static void sumOfDigits() {
		int n=1234;
		int sod=0;
		while(n>0) {
			sod=sod+n%10;
			n=n/10; //Removes the last digit from n. In integer division, 1234 / 10 = 123.
		}
		System.out.println(sod);
	}

	private static void numberOfDigits() {
		int n=1234;
		int nod=0;
		while(n>0) {
			n=n/10;//Removes the last digit from n. In integer division, 1234 / 10 = 123.
			nod++;
		}
		System.out.println(nod);
	}

	private static void oddWhileIf() {
		int i =1;
		while(i<=100) {
			if(i%2==1) {
				System.out.println(i);
			}
			i++;
		}
	}

	private static void evenWhileIf() {
		int i =1;
		while(i<=100) {
			if(i%2==0) {
				System.out.println(i);
			}
			i++;
		}
	}

	private static void whileDemo() {
		int i = 1;
		while(i<=15) {
			System.out.println(i+" "+"Gm");
			i++;
		}
	}
}