package methods;

class student{
	int stu_id;
	String stu_name;
	
	student(){
		stu_id=20;
		stu_name="Arasi";
		System.out.println("Student is created");
	}
	
	void display() {
		System.out.println("student id is "+stu_id);
		System.out.println("student name is "+stu_name);
	}
}
public class constructor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		student s=new student();
		s.display();

	}

}
