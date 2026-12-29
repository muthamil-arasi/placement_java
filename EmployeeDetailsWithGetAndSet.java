package encapsulation;

class Employee{
	private int empid;
	private String name;
	private double salary;
	
	public void setDetails(int empid,String name,double salary) {
		this.empid=empid;
		this.name=name;
		this.salary=salary;
	}
	public int getempid() {
		return empid;
	}
	public String getname() {
		return name;
	}
	public double getsalary() {
		return salary;
	}
}

public class EmployeeDetailsWithGetAndSet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// Employee Details: 
		// Create private variables empId, name and salary. Use getter and setter methods.
		Employee e=new Employee();
		e.setDetails(20,"Ramya",60000);
		System.out.print("Emp_id: "+e.getempid()+"\n"+"Name: "+e.getname()+"\n"+"Salary: "+e.getsalary());

	}

}
