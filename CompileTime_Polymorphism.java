package polymorphism;
// method overloading
// same method but different parameters
// datatype may change but the method name is same
class calculater{
	int add(int a,int b) {
		return a+b;
	}
	int add(int a,int b,int c) {
		return a+b+c;
	}
	double add(double a,double b) {
		return a+b;
	}
}
public class CompileTime_Polymorphism {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		calculater c=new calculater();
		System.out.println(c.add(10,2));
		System.out.println(c.add(10,2,10));
		System.out.println(c.add(10.5,2.5));

	}

}
