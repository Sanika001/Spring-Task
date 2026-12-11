package Task10AutowireConstructor;

public class Car 
{
	String carName;
	Engine petrolEngine;
	
	public Car(String carName, Engine petrolEngine)
	{
		this.carName = carName;
		this.petrolEngine = petrolEngine;
	}
	
	void displayCar()
	{
		System.out.println("Car Name:"+carName);
		petrolEngine.displayEngine();
	}

}
