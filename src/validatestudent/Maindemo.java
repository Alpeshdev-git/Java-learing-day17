package validatestudent;

import java.util.Scanner;

public class Maindemo {

	public static void main(String[] args) {
		System.out.println("Enter the username and Country");
		Scanner sc=new Scanner(System.in);
		String s1=sc.next();
		String s2=sc.next();
		UserRegistration u=new  UserRegistration(s1,s2);
		u.RegsiterUser(s2);

	}

}
