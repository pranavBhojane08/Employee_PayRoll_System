package Payroll;

import java.util.Scanner;

public class LoginSystem 
{
     private static final String USERNAME="admin";
     private static final String PASSWORD="12345";
     
     public boolean authenticate()
     {
    	 Scanner sc=new Scanner(System.in);
    	 
    	 System.out.println("======LOGIN REQUIRED");
    	 
    	 for(int attempts=3; attempts>0; attempts--)
    	 {
    		 System.out.println("Enter username: ");
    		 String user=sc.nextLine();
    		 
    		 System.out.println("Enter password: ");
    		 String pass=sc.nextLine();
    		 
    		 
    		 if(user.equals(USERNAME)&& pass.equals(PASSWORD))
    		 {
    			 System.out.println("\nLogin successfull! Welcome Admin");
    			 return true;
    		 }
    		 else
    		 {
    			 System.out.println("Invalid Credentials! Attempts left: "+(attempts-1));
    		 }
    	 }
    	 System.out.println("Too many faild attempts! Exiting program...");
    	 return false;
     }
}
