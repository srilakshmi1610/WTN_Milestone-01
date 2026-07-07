package oneDimensionalArray;

public class MaximumandMinimumElement {
	public static void main(String[] args) {

        int[] arr = {10, 50, 20, 5, 70, 15};

        int max = arr[0];
        int min = arr[0];

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] > max)
                max = arr[i];

            if (arr[i] < min)
                min = arr[i];
        }

        System.out.println("Maximum = " + max);
        System.out.println("Minimum = " + min);
    }
}
