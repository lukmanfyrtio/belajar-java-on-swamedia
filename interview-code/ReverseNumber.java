public class ReverseNumber {
    public static void main(String[] args) {
        int num=123;
        int rev=0;
        while (num!=0) {
            int digit = num % 10;  // Mengambil digit terakhir
            rev = rev * 10 + digit;  // Membalikkan digit
            num = num / 10;  // Menghapus digit terakhir
            System.out.println(rev);
        }

        System.out.println("Angka terbalik: " + rev);
    }
}
