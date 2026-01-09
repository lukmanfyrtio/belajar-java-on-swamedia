import java.util.HashSet;

public class RemoveDuplicateOnArray {
    public static void main(String[] args) {
        String[] a={"ab","ab","ac"};
        HashSet<String>map=new HashSet<>();
        for (String string : a) {
            map.add(string);
        }

        map.forEach(System.out::println);
    }
    
}
