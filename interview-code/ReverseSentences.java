public class ReverseSentences {
    public static void main(String[] args) {
        String[] a="Indonesia is country My".split(" ");
        String ans="";
        for (int i = a.length-1; i >=0 ; i--) {
            ans+=a[i]+" ";
        }
        System.out.println(ans);
    }
}
