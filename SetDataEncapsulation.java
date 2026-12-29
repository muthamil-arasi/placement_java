package encapsulation;

class Student{
	private int rollno;
	private String name;
	
	public void SetData(int r,String n) {
		rollno=r;
		name=n;
	}
	
	public void display() {
		System.out.println("Roll No: "+rollno);
		System.out.println("Name: "+name);
	}
}
public class SetDataEncapsulation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s=new Student();
		s.SetData(101,"arasi");
		s.SetData(102,"Ramya");
		s.display();
			
		

	}

}
