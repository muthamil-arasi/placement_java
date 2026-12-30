package inheritance;

class Animal{
	void eat() {
		System.out.println("the animal eats");
	}
	
}
class Dog extends Animal{
	void bark() {
		System.out.println("the dog is barking");
	}
	
}
class Cat extends Animal{
	void meow() {
		System.out.println("cat can meow");
	}
	
}
class puppy extends Dog{
	void weep() {
		System.out.println("puppy weeps");
	}
	
}
public class Hybride_Inheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Cat c=new Cat();
		puppy p=new puppy();
		c.meow();
		p.weep();

	}

}
