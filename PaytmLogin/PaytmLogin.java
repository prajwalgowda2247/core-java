class PaytmLogin{
  public static void main(String[] args){
	 getUserDetails("prajwalgowdap237@gmail.com",  "prajuu123"); 
  
  }
  
  static void getUserDetails(String mobileNumberOrEmail, String password){
	System.out.println("Log in to Paytm");
	System.out.println("Enter your Paytm mobile number or email:\n" + mobileNumberOrEmail);
	System.out.println("Paytm password:\n" + password);
	System.out.println("Forgot Password?");
  }
}