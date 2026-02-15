class Resturant{
	public static void main(String[] args){
		
		String resturantName = "Indraprastha";
		String ownerName = "Prajwal";
		long contact = 9901890604L;
		String address = "Trinity Complex, Adyar, near manglore";
		String branches[] = {"Hassan","Banglore","Mysore","Hubli"};
		String manager[] = {"Vinay","Madev","Suhas","Mohith"};
		
		System.out.println("The name of the resturant is:" +resturantName);
		System.out.println("The name of the owner is:" +ownerName);
		System.out.println("Address of the resturant is:" +address);
		System.out.println("Helpline number is:" +contact);
		System.out.println("The list of branches:" +branches.length);
		System.out.println("The name of the manegers are:" );
		
		for(String man: manager){
		  System.out.println(man);
		}
	}
}