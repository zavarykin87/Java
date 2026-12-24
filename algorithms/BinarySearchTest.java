public class BinarySearchTest {

    private static final BinarySearch binarySearch = new BinarySearch();

    public static void main(String[] args) {
        shouldReturnCorrectIndexOfItem();
        shouldReturnNegativeNumberWhenItemNotFound();
    }

    static void shouldReturnCorrectIndexOfItem() {
        int[] list = { 1, 2, 3, 4, 5 };
        int item = 4;
        int expected = 3;

        int actual = binarySearch.search(list, item);

        if (expected == actual) {
            System.out.println("shouldReturnCorrectIndexOfItem is true");
        } else {
            System.out.println("shouldReturnCorrectIndexOfItem is false");
        }
    }

    static void shouldReturnNegativeNumberWhenItemNotFound() {
        int[] list = { 1, 2, 3, 4, 5 };
        int item = 6;
        int expected = -1;

        int actual = binarySearch.search(list, item);

        if (expected == actual) {
            System.out.println("shouldReturnNegativeNumberWhenItemNotFound is true");
        } else {
            System.out.println("shouldReturnNegativeNumberWhenItemNotFound is false");
        }
    }

}
