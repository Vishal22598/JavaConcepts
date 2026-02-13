package real_example;

public class Docomo implements SIM{
	@Override
	public String sendSMS(String msg, Long mobileNumber) {
		return "DOCOMO: your SMS send successfully";
	}

	@Override
	public String dialCall(long mobileNumber) {
		return "Docomo: The number you are dialing is switched off, please dial after some time";
	}
}
