package real_example;

public class Vodafone implements SIM{
	@Override
	public String sendSMS(String msg, Long mobileNumber) {
		return "Vodafone: your SMS send successfully";
	}

	@Override
	public String dialCall(long mobileNumber) {
		return "Vodafone: The number you are dialing is not reachable, please dial after some time";
	}
}
