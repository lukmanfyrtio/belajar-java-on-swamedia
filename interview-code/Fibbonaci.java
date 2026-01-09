public class Fibbonaci {
    public static void main(String[] args) {
        // for (int i = 0; i < 10; i++) {
        // System.out.print(fibbonaci(i)+" ");
        // }
        int num1 = 0;
        int num2 = 1;
        for (int i = 0; i < 10; i++) {
            System.out.print(num1 + " ");
            int temp = num1 + num2;
            num1 = num2;
            num2 = temp;

        }
    }

    public static int fibbonaci(int n) {
        if (n <= 1) {
            return 1;
        } else {
            return fibbonaci(n - 1) + fibbonaci(n - 2);
        }
    }
}
