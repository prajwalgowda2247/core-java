class DigiLockerLogin{
  public static void main(String[] args){
	 getUserDetails("Prajwal Gowda G A", 04-05-2004,  "Male", 9901890604L, "prajwalgowdap237@gmail.com", "prajuu123") ;
  
  }
  
  static void getUserDetails(String fullName, int dateOfBirth, String gender, long mobileNumber, String emailId, String password){
	System.out.println("the full name of the user is:" + fullName);
	System.out.println("Date of birth is:" + dateOfBirth);
	System.out.println("Gender is:" + gender);
	System.out.println("Mobile number:" + mobileNumber);
	System.out.println("the email of the user is:\n" + emailId);
	System.out.println("the password of the user email is:\n" + password);
  } 
}