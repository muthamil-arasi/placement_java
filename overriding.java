package polymorphism;
class Animal{
	void sound() {
		System.out.println("Animals make sound");
	}
}
class Dog extends Animal{
	@Override
	void sound() {
		System.out.println("dog barks");
	}
}
class cat extends Animal{
	@Override
	void sound() {
		System.out.println("cat meow");
	}
}
public class overriding {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Dog d=new Dog();
		d.sound();
		cat c=new cat();
		c.sound();

	}

}
