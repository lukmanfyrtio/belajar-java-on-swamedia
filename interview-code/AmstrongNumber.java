public class AmstrongNumber {

    public static void main(String[] args) {
        int sum = 0, res, temp;
        int num = 153;
        temp = num;
        while (num > 0) {
            res = num % 10;
            num = num / 10;
            sum = sum + (res * res * res);
            System.out.println(num+"-"+res+"-"+sum);
        }
        if (temp == sum) {
            System.out.println("amstrong");
        } else {
            System.out.println("not amstrong");
        }
    }
}
