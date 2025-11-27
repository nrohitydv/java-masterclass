import java.util.Arrays;
import java.util.Scanner;

public class Main  {
    public static void main(String[] args) {
        int[] array=readIntegers();
        System.out.println(Arrays.toString(array));
        int minimumNumber=findMin(array);
        System.out.println("Minimum number is "+minimumNumber);


    }

    public static int[] readIntegers(){
        Scanner input = new Scanner(System.in);
        System.out.println("Please enter numbers separated by commas");
        String num = input.nextLine();
        String[] splits = num.split(",");
        int[] nums = new int[splits.length];
        for(int i = 0; i < splits.length; i++){
            nums[i]=Integer.parseInt(splits[i].trim());
        }
        return nums;


    }
    public static int findMin(int[] arr){
        int min=Integer.MAX_VALUE;
        for(int el:arr){
            if(el<min){
                min=el;
            }

        }
        return min;
    }
}
