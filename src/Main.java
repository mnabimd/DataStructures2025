//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    // Linear Search and Binary
    public static void BubbleSort(int[] a) {
        int outer, inner;

        for (outer = a.length - 1; outer > 0; outer--) {
            for (inner = 0; inner < outer; inner++) {
                // Only if left item is greater than right one
                // swap the items
                if (a[inner] > a[inner + 1]) {
                    int temp = a[inner];
                    a[inner] = a[inner + 1];
                    a[inner + 1] = temp;
                }
            }
        }
    }
    public static void printMyArray(int[] theArray) {
        for (int i = 0; i < theArray.length; i++) {
            System.out.println("Index " + i + " is: " + theArray[i]);
        }
    }

    public static void main(String[] args) {
        int[] myArray = {8, 6, 7, 3, 10, 11};

        // printMyArray(myArray);

        BubbleSort(myArray);

        printMyArray(myArray);
    }
}