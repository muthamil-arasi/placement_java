package polymorphism;

// polymorphism achived through inheritance
// same method name
// but different object produce different output
class Animal{
	void sound() {
		System.out.println("Animal makes sound");
	}
}
class Dog extends Animal{
	void sound() {
		System.out.println("dog barks");
	}
}
class cat extends Animal{
	void sound() {
		System.out.println("cat meow");
	}
}
public class Polymorphhism_eg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Animal a=new Dog();
		a.sound();
		a=new cat();
		a.sound();

	}

}
