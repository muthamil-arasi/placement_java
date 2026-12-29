package oop;

public class MethodOverloading {
	static int add(int a,int b) {
		return a+b;
	}
	static int add(int s) {
		return s;
	}
	static int add(int a,int b,int c) {
		return a+b+c;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(add(1,2));
		System.out.println(add(7));
		System.out.println(add(1,2,3));

	}

}
