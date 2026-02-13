package real_example;

public interface SIM {
	public String sendSMS(String msg, Long mobileNumber);
	public String dialCall(long mobileNumber);
}
