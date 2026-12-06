package java_for_testers;

public class Car extends Vehicle {
	int doors;
	Car(String brand, int doors){
		super(brand);
	}
	@Override void start(){
		System.out.println(brand + " car: push button start");
	}
}
