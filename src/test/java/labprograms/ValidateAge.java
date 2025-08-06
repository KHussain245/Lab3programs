package labprograms;

import java.util.Scanner;

class AgeException extends Exception {
    public AgeException(String message) {
        super(message);
    }
}

public class ValidateAge {
    public static void main(String[] args) throws AgeException {
//        int age = 13;
    	
    	Scanner sc = new Scanner(System.in);
    	System.out.print("Enter Age :");
    	int age = sc.nextInt();
    	
        if (age <= 15) {
            throw new AgeException("Age must be greater than 15");
        } else {
            System.out.println("Age is valid: " + age);
        }
    }
}
