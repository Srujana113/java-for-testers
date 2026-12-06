package java_for_testers;

public class Bike extends Vehicle {
	Bike(String brand){
		super(brand);
	}
	@Override void start() {
		super.start();
		System.out.println(brand + " bike: kick start");
	}
}
