import java.util.Arrays;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        int[] array1=getRandomArray(10);
        System.out.println(Arrays.toString(array1));
        int[] array2=Arrays.copyOf(array1,array1.length);
        Arrays.sort(array2);
        System.out.println(Arrays.toString(array2));
        int[] array3=Arrays.copyOf(array2,array2.length-5);
        System.out.println(Arrays.toString(array3));
        int[] array4=Arrays.copyOf(array2,array2.length + 2);
        System.out.println(Arrays.toString(array4));

        String[] nameChecking={"ram","shyam","rahul","dhiraj","hritik"};
        Arrays.sort(nameChecking);
        System.out.println(Arrays.toString(nameChecking));
        if(Arrays.binarySearch(nameChecking,"hritik")>=0) {
            System.out.println("name found.");
        }
        int[] num1={1,2,3,4,5};
        int[] num2={1,2,3,4,5};
        if(Arrays.equals(num1,num2)) {
            System.out.println("both are equals");
        }else{
            System.out.println("both are not equals");
        }




    }
    public static int[] getRandomArray(int length) {
        Random random = new Random();
        int[] array = new int[length];
        for (int i = 0; i < array.length; i++) {
            array[i] = random.nextInt(100);
        }
        return array;
    }
}
