package arraypracticebasic;

public class SumArray {
    public static void main(String[] args) {
        int [] arr = {54,7,2,1,3,0,5};
        int sum  = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];

        }
        System.out.println("sum of the array elements is = " + sum);
    }
}
