public class LargestInArray {
    public static void main(String[] args) {
        int[] arr ={5,4,1,6,9,8,21,7,56,84,36};

    int largest =arr[0];
    for(int i=0;i<arr.length;i++){
        if(arr[i]>largest){
            largest=arr[i];
        }
    }
    System.out.println("Largest element in array is: "+largest);
    }
    
}
 // added a new line here 