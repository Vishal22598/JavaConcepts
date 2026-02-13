package real_example;

public class Mobile {
	private SIM sim;
	
	public void insertSIM(String simName) throws Exception{
		//reflection api
		Class simclass = Class.forName("real_example." + simName);
		Object simobject = simclass.newInstance();
		
		if(simobject instanceof SIM)
			sim = (SIM)simobject;
		else
			throw new Exception("Invalid SIM");
	}
	
	public String sendSMS(String msg, Long mobileNumber) {
		return sim.sendSMS(msg, mobileNumber);
	}
	
	public String dialcall(Long mobileNumber) {
		return sim.dialCall(mobileNumber);
	}
}
