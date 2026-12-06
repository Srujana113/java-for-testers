package java_for_testers;

public class EmployeeTest {

	public static void main(String[] args) {
		Employee e1 = new Employee(101, "Ravi", 50000);
		Employee e2 = new Employee(102, "Priya");
		Employee e3 = new Employee(103, "shuu",-5000);
		e1.giveRaise(10);        // 55000.0
		e2.setSalary(0);        // rejected, stays 25000.0
		e1.display();
		e2.display();
		e3.display();
		System.out.println("Total employees: " + Employee.count);   // 2
	}

}
