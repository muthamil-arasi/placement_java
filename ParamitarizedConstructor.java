package methods;

class student1{
	int id;
	String name;
	
	student1(int i,String n){
		id=i;
		name=n;
	}
	void display() {
		System.out.println("student id is "+id);
		System.out.println("student name is "+name);
	}
}

public class ParamitarizedConstructor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		student1 s1=new student1(90,"atchaya");
		student1 s2=new student1(20,"ramya");
		s1.display();
		s2.display();

	}

}
