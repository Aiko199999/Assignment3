public class HeapSort {
    public void sort(int[] arr) {
        int n = arr.length;
        for (int i = n / 2 - 1; i >= 0; i--)
            heapify(arr, n, i);

        for (int i = n - 1; i > 0; i--) {
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;
            heapify(arr, i, 0);
        }
    }

    private void heapify(int[] arr, int n, int i) {
        int larg = i;
        int l = 2 * i + 1;
        int r = 2 * i + 2;

        if (l < n && arr[l] > arr[larg]) larg = l;
        if (r < n && arr[r] > arr[larg]) larg = r;

        if (larg != i) {
            int swap = arr[i];
            arr[i] = arr[larg];
            arr[larg] = swap;
            heapify(arr, n, larg);
        }
    }
}