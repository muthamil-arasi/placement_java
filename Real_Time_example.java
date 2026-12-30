package inheritance;
class Person{
	String name;
	int age;
	Person(String name, int age){
		this.name=name;
		this.age=age;
		System.out.println("Person contructor is called");
	}
	
}
class Employee extends Person{
	int emp_id;
	double salary;
	Employee(String name,int age,int emp_id,double salary){
		super(name,age);
		this.emp_id=emp_id;
		this.salary=salary;
		System.out.println("Employee Constructor ");
	}
	
}
class Manager extends Employee{
	String department;
	Manager(String name,int age,int emp_id,double salary,String department){
		super(name,age,emp_id,salary);
		this.department=department;
		System.out.println("Manager Constructor is Called");
		
		
	}
	void display() {
		System.out.println("Name: "+name);
		System.out.println("Age: "+age);
		System.out.println("Employee id : "+emp_id);
		System.out.println("Salary: "+salary);
		System.out.println("Department: "+department);
	}
	
}

public class Real_Time_example {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Manager m=new Manager("arasi",25,101,50000,"Full stack Developement");
		m.display();

	}

}
