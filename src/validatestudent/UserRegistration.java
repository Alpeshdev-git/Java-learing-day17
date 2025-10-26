package validatestudent;

public class UserRegistration {
	 private String Username;
     private String UserCountry;
     
     public UserRegistration(String username,String country)
     {
    	 this.UserCountry=country;
    	 this.Username=username;
     }
     
     public void RegsiterUser(String name)
     {
    	try
    	{
    		 if(name.equals("India"))
        	 {
        		 System.out.println("User Registration done succesfully");
        	 }
    		 else
    		 {
    			 throw new InvalidCountryException();
    		 }
    	}
    	catch(InvalidCountryException e)
    	{
    		System.out.println(e);
    	}
     }
}
