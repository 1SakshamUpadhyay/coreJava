// Java Program to Perform Sorting Using an Object of a Class
class Sorter {
    // Method to sort an array in ascending order
    public void sortArray(int[] array) {
        for (int i = 0; i < array.length - 1; i++) {
            for (int j = i + 1; j < array.length; j++) {
                if (array[i] > array[j]) {
                    int temp = array[i];
                    array[i] = array[j];
                    array[j] = temp;
                }
            }
        }
    }

    // Method to print an array
    public void printArray(int[] array) {
        for (int num : array) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}

public class Skl_Practice {
    public static void main(String[] args) {
        int[] array = { -5, -9, 8, 12, 1, 3 };

        // Create an object of the Sorter class
        Sorter sorter = new Sorter();

        System.out.println("Original array:");
        sorter.printArray(array); // Call the printArray method

        sorter.sortArray(array); // Call the sortArray method

        System.out.println("Sorted array in ascending order:");
        sorter.printArray(array); // Call the printArray method again
    }
}
