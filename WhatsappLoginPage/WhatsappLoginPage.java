class WhatsappLoginPage{
  public static void main(String[] args){
	  getUserDetails( "9901890604", 2247, "Login with otp");
	  
  }
  
  static void getUserDetails(String phoneNumber, int otp, String loginMethod){
	 System.out.println("---Whatsapp Login Page--");
	System.out.println("the phone numberof the user is:" + phoneNumber);
	System.out.println("the Login Method is:" + loginMethod);
	System.out.println("otp entered:" + otp); 
  }
}