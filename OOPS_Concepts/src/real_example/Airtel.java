package real_example;

public class Airtel implements SIM{

	@Override
	public String sendSMS(String msg, Long mobileNumber) {
		return "Airtel: your SMS send successfully";
	}

	@Override
	public String dialCall(long mobileNumber) {
		return "Airtel: The number you are dialing is busy, please dial after some time";
	}
	
}
