package conditionalStatements;

public class CheckTriangleFormesOrNot {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=3;
		int b=4;
		int c=5;
		if(a+b>c && a+c>b && b+c>a) {
			System.out.print("triangle is possible");
		}
		else {
			System.out.print("triangle is not possible");
		}

	}

}
