public class BubbleSort {
    public static void main(String[] args) {
        int[] a={2,1,4,7,2,3};
        bubbleSort(a);
        for (int i : a) {
            System.out.print(i+" ");
        }
    }

    public static void bubbleSort(int[] data){
        int length=data.length;
        for (int i = 0; i < length-1; i++) {
            for (int j = 0; j < data.length-i-1; j++) {
                if(data[j]>data[j+1]){
                    int temp=data[j];
                    data[j]=data[j+1];
                    data[j+1]=temp;
                }
            }
        }
    }
    
}
