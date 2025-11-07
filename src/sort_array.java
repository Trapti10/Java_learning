public class sort_array {

    public static void main(String[] args) {
        int [] arr = {10, 20, 30, 40, 50, 60, 70};
        int size = arr.length;
        for(int i = 1; i<size ; i++){
            if(arr[i-1]>arr[i]){
                System.out.println("Array not sorted");
                return;
            }

        }



        System.out.println("Array is already sorted");


    }
}