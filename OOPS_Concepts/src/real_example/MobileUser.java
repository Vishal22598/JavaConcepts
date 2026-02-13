package real_example;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class MobileUser {
	public static void main(String[] args) throws Exception {
		Mobile iphone = new Mobile();
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		System.out.println("Inser SIM: ");
		String simName = br.readLine();
		
		iphone.insertSIM(simName);
		System.out.println();
		
		System.out.println("Type 1 and press <Enter> key to send SMS");
		System.out.println("Type 2 and press <Enter> key to make call");
		
		System.out.print("Enter option: ");
		String option = br.readLine();
		
		String resp;
		if(option.contains("1")) {
			System.out.println("Type message and press <Enter> key: ");
			String msg = br.readLine();
			
			System.out.println("Type mobile number and press <Enter> key: ");
			String mobileNumber = br.readLine();
			
			resp = iphone.sendSMS(msg, Long.parseLong(mobileNumber));
			System.out.println(resp);
		}
		else if(option.contains("2")) {
			System.out.println("Type mobile number and press <Enter> key: ");
			String mobileNumber = br.readLine();
			
			resp = iphone.dialcall(Long.parseLong(mobileNumber));
			System.out.println(resp);
		}
		else {
			System.out.println("Invalid option");
		}
	}
}
