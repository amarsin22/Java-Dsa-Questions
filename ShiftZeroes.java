public class ShiftZeroes{
  public static void shiftZeroes(int [] arr){
    int n= arr.length;
    int index = 0;

    for(int i=0; i < n; i++){
      if(arr[i] != 0){
        arr[index] = arr[i];
        index++;
      }
    }
    while (index < n){
      arr[index]=0;
      index++;
    }
  }
  public static void main(String[] args) {
    int [] arr = {0,1,3,5,7,0,0,2,6};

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