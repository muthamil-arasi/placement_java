package single_inheritance_eg;
class vehicle{
	String Brand="bmw";
	float speed=200;

	void start() {
		System.out.println("the vehicle is started");
	}
}
class car extends vehicle{
	String model="innova";
	void displaycardetails(){
	        System.out.println("Brand: " + Brand);
	        System.out.println("Speed: " + speed);
	        System.out.println("Model: " + model);
		
	}
	
}

public class Vehicle_Car {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		3. Vehicle and Car
//		- Parent class: Vehicle
//		- Variables: brand, speed
//		- Method: start()
//		- Child class: Car
//		- Variable: model
//		- Method: displayCarDetails()
		car c=new car();
		c.start();
		c.displaycardetails();
		
	}

}
