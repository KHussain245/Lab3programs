package labprograms;

import java.util.Arrays;

public class ArraySorting {

	public static void main(String[] args) {
        String[] arr = {"Banana", "Apple", "Mango", "Grapes"};

        System.out.println("Before Sorting Array: " + Arrays.toString(arr));

        Arrays.sort(arr); 

        System.out.println("After Sorting Array : " + Arrays.toString(arr));
    }
}




