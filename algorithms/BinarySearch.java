public class BinarySearch {

    // предполагается, что на входе отсортированный массив.
    public int search(int[] list, int item) {
        int low = 0;
        int high = list.length - 1;

        while (low <= high) {
            int middle = (low + high) / 2;
            int guess = list[middle];
            if (guess == item) {
                return middle;
            } else if (guess > item) {
                high = middle - 1;
            } else {
                low = middle + 1;
            }
        }
        return -1;
    }
}
