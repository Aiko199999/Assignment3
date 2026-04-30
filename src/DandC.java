public class DandC {
    public static class Pair {
        public int min;
        public int max;
    }

    public Pair findRange(int[] arr, int low, int high) {
        Pair result = new Pair();

        if (low == high) {
            result.min = arr[low];
            result.max = arr[low];
            return result;
        }
        if (high == low + 1) {
            if (arr[low] < arr[high]) {
                result.min = arr[low];
                result.max = arr[high];
            } else {
                result.min = arr[high];
                result.max = arr[low];
            }
            return result;
        }

        int mid = (low + high) / 2;
        Pair leftResult = findRange(arr, low, mid);
        Pair rightResult = findRange(arr, mid + 1, high);

        result.min = Math.min(leftResult.min, rightResult.min);
        result.max = Math.max(leftResult.max, rightResult.max);

        return result;
    }
}