package oneDimensionalArray;

import java.util.Arrays;

public class Largest2andSmallest2Numbers {
	public class Question5 {

	    public static void main(String[] args) {

	        int[] arr = {12, 45, 3, 89, 56, 21};

	        Arrays.sort(arr);

	        System.out.println("Smallest: " + arr[0] + " " + arr[1]);
	        System.out.println("Largest: " + arr[arr.length - 2] + " " + arr[arr.length - 1]);
	    }
}
}
