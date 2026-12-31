package single_inheritance_eg;
class Animal{
	void eat() {
		System.out.println("the animal is eating");
	}
}
class Dog extends Animal {
	void bark() {
		System.out.println("the dog is barking");
	}
}

public class Animal_Dog {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		2. Animal and Dog
//		- Parent class: Animal
//		- Method: eat()
//		- Child class: Dog
//		- Method: bark()
//		- Create a Dog object and call both methods
		Dog d=new Dog();
		d.eat();
		d.bark();

	}

}
