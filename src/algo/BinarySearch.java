package algo;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class BinarySearch {
    public static void main(String[] args) {
        System.out.println("Hello and welcome!");
        System.out.println(binarySearch(101));
    }

    public static int binarySearch(int N){
        int[] arr = {1,3,4,6,7,8,9,10,11,13,15,18,35,100};
        int i =0, j= arr.length -1;
        do{// 123456
            int mid = (j + i)/2;
            System.out.println("i, j, mid = "+i+", "+j+", "+mid);
            if(N == arr[mid] ) {
                return mid;
            }else if(N < arr[mid] ) {
                j = mid -1;
            }else {
                i = mid + 1;
            }
        }while(i < j );
        return -1;
    }

}