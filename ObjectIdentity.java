package methods;

class Student{
	int id;
	String name;
	int mark;
	
	Student(){
		id=10;
		name="Arasi";
		mark=90;
	}
	Student(int i,String n){
		id=i;
		name=n;
		mark=0;
	}
	Student(int i,String n,int m){
	    id=i;
		name=n;
		mark=m;
	}
	void display() {
		System.out.println(id+" "+name+" "+mark);
	}
}

public class ObjectIdentity {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s1=new Student();
		Student s2=new Student(102,"nikhil");
		Student s3=new Student(103,"Ramya",80);
		
		s1.display();
		s2.display();
		s3.display();

	}

}
