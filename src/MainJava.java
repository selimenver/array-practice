public class MainJava {
    public static void main(String[] args){
        int[] nums = {5,3,1,8};
        printArrayInReverse(nums);

    }
    public static int sumOfNumbersInArray(int[] array){
        int sum = 0;
        for (int num : array){
            sum+=num;
        }
        return sum;
    }
    public static void printNeatly(int[] array){
        for (int i = 0; i < array.length; i++){
            if (i == array.length-1){
                IO.print(array[i]);
            }
            else{
                IO.print(array[i]  + ", " );
            }
        }
    }
    public static void printArrayInReverse(int[] array){
        for (int i = array.length - 1; i >= 0; i--){
            IO.println(array[i]);
        }
    }

}

