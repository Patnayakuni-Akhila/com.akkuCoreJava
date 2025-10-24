package com.akkuCoreJava.welcome;

public class ForEachLoop {
	public static void main(String[] args) {
		//homogeneous data - same kind of data allowed in arrays
		/***int[] marks; int []marks; int marks[]; array can be declared any three of the ways***/
		//for each only uses for arrays and collections
		//for each dont have control on index ,prints each n every element sequently
		//arryInto();
		//runConfigurationsArgs(args);
		//strngLoopsArray();
		//evenOddWithOutCondition();
	}
	private static void evenOddWithOutCondition() {
		int x=4;
		String[] result = {"even","odd"}; //index 0 is even ,index 1 is odd
		System.out.println(result[x%2]); //num divisible by 2 is 0 so even 
	}
	private static void stringLoopsArray() {
		String[] names = {"nani","chinni","anju","sanju"};
		int i =0;
		System.out.println("Do while op");
		do {
			System.out.println(names[i]);
			i++;
		} while(i<names.length);
		int j =0;
		System.out.println("While op");
		while(j<names.length) {
			System.out.println(names[j]);
			j++;
		}
		System.out.println("For op");
		for(int k=0;k<names.length;k++) {
			System.out.println(names[k]);
		}
		System.out.println("For each");
		for(String a: names) { //for each dont have control on index ,prints each n every element sequently
			System.out.println(a);
		}
	}
	private static void runConfigurationsArgs(String[] args) {
		System.out.println(args[0]);
		System.out.println(args[1]);
		System.out.println(args[2]);
		System.out.println("Size is :"+args.length);
	}

	private static void arryInto() {
		int[] marks= {1,2,3,4,5};
		System.out.println(marks[2]);
	}
}
