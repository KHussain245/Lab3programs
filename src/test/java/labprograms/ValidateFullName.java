package labprograms;

//import java.util.Scanner;

class NameBlankException extends Exception {
    public NameBlankException(String message) {
        super(message);
    }
}

public class ValidateFullName {
    public static void main(String[] args) throws Exception {
        String firstName = "";
        String lastName = "Hussain";
//    	Scanner sc = new Scanner(System.in);
//    	System.out.println("Enter First Name :");
//    	String str1 = sc.next();
//    	System.out.println("Enter Last Name :");
//    	String str2 = sc.next();
    	

        if (firstName.isBlank() || lastName.isBlank()) {
            throw new NameBlankException("First name or last name cannot be blank");
        } else {
            System.out.println("Full Name: " + firstName + " " + lastName);
        }
    }
}
