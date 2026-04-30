public class BinarySearch {
    public int search(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            System.out.println("Low: " + low + " High: " + high + " Mid Index: " + mid + " (Value: " + arr[mid] + ")");

            if (arr[mid] == target) return mid;

            if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }
}