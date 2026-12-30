package inheritance;
class Animals{
	void eat() {
		System.out.println("Animal is eating");
	}
}
class Dogs extends Animals{
	void bark() {
		System.out.println("Dog is braking");
	}
}
class puppyies extends Dogs{
	void weep() {
		System.out.println("Puppy weeping");
	}

public class Multi_Level_Inheritance_one {
	public static void main(String[] args) {
		puppyies p1=new puppyies();
		p1.weep();
		p1.bark();
		p1.eat();
	}
}

}
