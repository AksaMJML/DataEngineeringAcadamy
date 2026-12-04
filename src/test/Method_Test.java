package test;

public class Method_Test {

	void addition() {
		int a = 10;
		int b = 20;
		int c = a+b;
		System.out.println("Addition is " + c);
	}
	
	void substraction(int a , int b) {
		int c = a - b;
		System.out.println("Subs is " + c);
	}
	
	int result (int a , int b) {
		int e = a * b;
		return e;
	}
	
	public static void main(String[] args) {
	Method_Test caller = new Method_Test();
	caller.addition();
	caller.substraction(30, 5);
	int e = caller.result(5, 4);
	System.out.println("result is " + e);
	}
}
