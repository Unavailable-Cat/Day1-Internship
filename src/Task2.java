class Employee {
	int id;
	String name;
	String department;
	int salary;
	
	Employee(){
		this.id=1;
		this.name="Sanket";
		this.department="IT";
		this.salary=50000;
	}
	Employee(int id,String name,String department,int salary){
		this.id=id;
		this.name=name;
		this.department=department;
		this.salary=salary;
	}
	
	public String toString() {
		return "{"+"id: "+ this.id+" || name: "+this.name + " || department: "+ this.department + " || salary"+ this.salary+"}"; 
	}
}
public class Task2 {
	public static void main(String args[]) {
		Employee defaultEmployee=new Employee();
	    Employee certainEmployee=new Employee(2,"pyucsh","HR",60000);
	    
	    System.out.println("Default: "+defaultEmployee);
	    System.out.println("Specific: "+certainEmployee);
	}
    
}
