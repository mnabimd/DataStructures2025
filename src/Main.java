//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    // Linear Search and Binary
    public static void main(String[] args) {
        System.out.println("Linear Search Algorithm and Binary Search Algorithm");

        int[] my_list = {2, 6, 9, 3, 5};

        int x = LinearSearch(my_list, 10);

        System.out.println(x);

    }

    public static int LinearSearch(int[] array, int key) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == key) {
                return i;
            }
        }
        return -1;
    }

    public static int binarySearch(int[] array, int key) {
        int low = 0;
        int high = array.length - 1;

        int j = 0;
        while (low <= high) {
            j++;
            System.out.println("Iteration Count: " + j );
            int mid = low + (high - low) / 2;

            if (array[mid] == key) {
                return mid;
            }

            // skip the left side
            if (array[mid] < key) {
                low = mid + 1;
            } else {
                // skip the right side
                high = mid - 1;
            }
        }

        return -1;
    }
}