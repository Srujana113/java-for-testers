package java_for_testers;

public class VehicleTest {

	public static void main(String[] args) {
		Vehicle[] garage = { new Car("Honda", 4), new Bike("Yamaha"), new Vehicle("Generic") };
		for (Vehicle v : garage) {
		    v.showBrand();
		    v.start();
		}
		Car c = new Car("Tata", 4);
		c.start();
		Vehicle v = c; 
		v.start();
	}

}
