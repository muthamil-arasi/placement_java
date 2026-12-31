package single_inheritance_eg;

class Dad{
	int money=2000;
	void ShowMoney() {
		System.out.println("the dad's money is "+money);
	}
	
	
}
class Son extends Dad{
	void buyThings() {
		System.out.println("son is buying things");
	}
	
}
public class Dad_Son {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// 1. Dad and Son – Money
//		- Create a Dad class with money = 2000.
//				- Create a Son class that inherits Dad.
//				- Create a method showMoney() in Dad.
//				- Create a method buyThings() in Son.
//				- Access both methods using the Son object
		
		Son s=new Son();
		s.ShowMoney();
		s.buyThings();
	}

}
