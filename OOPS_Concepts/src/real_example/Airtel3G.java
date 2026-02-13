package real_example;

public class Airtel3G extends Airtel implements SIM3G{

	@Override
	public void videoCall() {
		System.out.println("Airtel3G: Video Call");
	}

}
