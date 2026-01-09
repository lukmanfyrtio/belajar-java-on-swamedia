import java.util.Arrays;

public class RotateArray {
    public static void rotate(int[] nums, int k) {
        if (k > nums.length) {
            k = k % nums.length;
        }
        // System.out.println(k);
        int[] result = new int[nums.length];
        for (int i = 0; i < k; i++) {
            result[i] = nums[nums.length - k + i];
            System.out.println(
                    String.format("result[%s]=nums[%s-%s+%s]=%s", i, nums.length, k, i, nums[nums.length - k + i]));
        }
        System.out.println(Arrays.toString(result));
        int j = 0;
        for (int i = k; i < nums.length; i++) {
            result[i] = nums[j];
            j++;
        }
        System.arraycopy(result, 0, nums, 0, nums.length);

    }

    public static void rotateReverse(int[] arr, int order) {
        if (arr == null || arr.length == 0 || order < 0) {
            throw new IllegalArgumentException("Illegal argument!");
        }
        if (order > arr.length) {
            order = order % arr.length;
        }
        System.out.println(String.format("original=%s", Arrays.toString(arr)));
        // length of first part
        int a = arr.length - order;
        System.out.println("first");
        reverse(arr, 0, a - 1);
        System.out.println("second");
        reverse(arr, a, arr.length - 1);
        System.out.println("all");
        reverse(arr, 0, arr.length - 1);
        
    }

    public static void reverse(int[] arr, int left, int right) {
        if (arr == null || arr.length == 1)
            return;
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            System.out.println(String.format("arrays=%s , left=%s ,right=%s", Arrays.toString(arr),left,right));
            left++;
            right--;
        }
    }

    public static void main(String[] args) {
        int[] nums = { 1, 2, 3, 4, 5, 6, 7 };
        rotateReverse(nums, 3);
        System.out.println(Arrays.toString(nums));
    }
}
