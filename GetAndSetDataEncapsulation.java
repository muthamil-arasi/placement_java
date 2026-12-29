package encapsulation;

class Student{
	private int age;
	
	public void setage(int age) {   // set have parameters
		this.age=age;    // this reffers to the current object
	}
	public int getage() {  // get have no parameters
		return age;
	}
}

public class GetAndSetDataEncapsulation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Student s=new Student();
		s.setage(20);
		System.out.println(s.setage());

	}

}
