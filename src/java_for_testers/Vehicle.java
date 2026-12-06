package java_for_testers;

public class Vehicle {
	protected String brand;
	 Vehicle(String brand) {
		this.brand=brand;
	}
	 void start() {
		 System.out.println("Vehicle starting");
	 }
	 void showBrand() {
		 System.out.println("Brand: " + brand);
	 }
}
