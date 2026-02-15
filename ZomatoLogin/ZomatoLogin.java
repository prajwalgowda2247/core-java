lass ZomatoLogin{
  public static void main(String[] args){
	  getUserDetails("Prajwal Gowda G A", "prajwalgowdap237@gmail.com",  "prajuu123");
  
  }
  
  static void getUserDetails(String fullName, String emailId, String password){
	System.out.println("--Sign up or log in to Zomato--");
	System.out.println("the full name of the user is:" + fullName);
	System.out.println("the email of the user is:\n" + emailId);
	System.out.println("the password of the user email is:\n" + password);
  }	
}