class NykaaLogin{
  public static void main(String[] args){
	  getUserDetails("Prajwal Gowda G A", 9901890604L, "prajwalgowdap237@gmail.com",  "prajuu123");
  
  }
  static void getUserDetails(String fullName, long mobileNumber, String emailId, String password){
	System.out.println("--NYKAA--");
	System.out.println("the full name of the user is:" + fullName);
	System.out.println("Mobile number:" + mobileNumber);
	System.out.println("the email of the user is:\n" + emailId);
	System.out.println("the password of the user email is:\n" + password);
  }	
}