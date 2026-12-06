package java_for_testers;

public class Employee {
	private int id; 
	private String name; 
	private double salary;
	static String company = "TechCorp";
	static int count = 0;
	Employee(int id, String name, double salary){
		this.id=id;
		this.name=name;
		setSalary(salary);
		count++;
	}
	Employee(int id, String name){
		 this(id, name, 25000);
	}
	public int getId() { return id; }
	public String getName() { return name; }
	public double getSalary() { return salary; }
	public void setSalary(double salary) {
		if(salary<=0) {
			System.out.println("Invalid salary amount");
			return;
		}
		this.salary=salary;
	}
	public void giveRaise(double percent) {
		if(percent<=0) {
			System.out.println("Invalid percentage");
			return;
		}
		salary = salary + salary * percent / 100;
	}
	public void display() {
		System.out.println(getId()+" | "+getName()+" | "+getSalary()+" | "+company);
	}
}
