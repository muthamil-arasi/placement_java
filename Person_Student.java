package single_inheritance_eg;
class person{
	String name="nithya";
	int age=18;
	
}
class student extends person{
	int rollno=121;
	int marks=90;
	void display() {
		System.out.println("name: "+name);
		System.out.println("age: "+age);
		System.out.println("rollno : "+rollno);
		System.out.println("marks: "+marks);
	}
	
}
public class Person_Student {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		4. Person and Student
//		- Parent class: Person
//		- Variables: name, age
//		- Child class: Student
//		- Variables: rollNo, marks
//		- Display all details using the child object.
		student s=new student();
		s.display();

	}

}
