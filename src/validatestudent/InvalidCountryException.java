package validatestudent;

public class InvalidCountryException extends Exception{
//        
//	public String name;
//	
//	public InvalidCountryException(String name)
//	{
//		this.name=name;
//	}
	
	public String toString()
	{
		return "User outside india cannot be registerd";
	}
        
}
