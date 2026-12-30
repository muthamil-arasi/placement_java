package inheritance;
class Ainmal{
	void eat() {
		System.out.println("Animal is eating");
	}
}
class Dog extends Animal{
	void bark() {
		System.out.println("Dog braking");
	}
}
class cat extends Animal{
	void meow() {
		System.out.println("Meow Meow");
	}
}
public class Hierarchical_Inheritance {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Dog d=new Dog();
		d.bark();
		d.eat();
		cat c=new cat();
		c.eat();
		c.meow();

	}

}
