package real_example;

public class Uninor implements SIM{

	@Override
	public String sendSMS(String msg, Long mobileNumber) {
		return "Uninor: you msg send succussfully";
	}

	@Override
	public String dialCall(long mobileNumber) {
		return "Uninor: Your call is forwarding to voicemail";
	}

}
