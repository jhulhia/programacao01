package aula01;

public class Main {
 //static void myMethod() {
	// System..println("Hello World");
 //}
	//public static void main(String[] args) {
		//myMethod();
		
 // Create a Main class

	
	//Create a fullThrottle() method
	public void fullThrottle() {
		System.out.println("The car is going as fast as it can!");
	}
	//Create a speed() method and add a parameter
	public void speed(int maxSpeed) {
		System.out.println("Max speed is: " + maxSpeed);
	}
	
	//Inside main, call the methods on the myCar object
	public static void main(String[] args) {
		Main myCar = new Main();   //createa myCar object
		myCar.fullThrottle();      //call the fullThhrottle() method
		myCar.speed(200);          //cll he speed() method
	}
}