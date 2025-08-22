public class ShiftZeroesTwoPoiner {
  public static void shiftZeroes(int [] arr){
    int j =0;
    for(int i =0; i< arr.length; i++){
      if(arr [i] != 0){
        int temp = arr[i];
        arr[i]= arr[j];
        arr[j]= temp;
        j++;
      }
    }
  }
  public static void main(String[] args) {
    int arr[] ={0,1,3,6,0,0,5,6,0,4,0,2};
    System.out.println("Original Array: ");
    for(int num : arr){
      System.out.print(num + " ");
    }
    shiftZeroes(arr);

    System.out.println("\nArray after shifting zeroes");
    for(int num : arr){
      System.out.print(num + " ");
    }
  }

}
