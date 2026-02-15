class AmazonLogin{
  public static void main(String[] args){
	  getUserDetails("prajwalgowdap237@gmail.com",  "prajuu123");
  
  }
  
  static void getUserDetails(String mobileNumberOrEmail, String password){
	 System.out.println("--Login--");
	System.out.println("Email or mobile phone number:\n" + mobileNumberOrEmail);
	System.out.println("Password:\n" + password);
	System.out.println("Forgot Password?"); 
  }
}