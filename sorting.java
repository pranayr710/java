import java.util.Arrays;

public class sorting {
    
    public static void selectionsort(int arr[]){
        int len=arr.length;
        for(int i=0;i<len;i++){
            int st=i;
            for(int j=i+1;j<len;j++){
                if(arr[st]>arr[j]){
                    st=j;
                }
            }
            int temp=arr[st];
            arr[st]=arr[i];
            arr[i]=temp;
        }
        System.out.println(Arrays.toString(arr));
    }

    public static void bubblesort(int arr[]){
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length-i-1;j++){
                if(arr[i]<arr[j]){
                    int temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
            }
        }
        System.out.println(Arrays.toString(arr));
    }
<<<<<<< HEAD
=======
>>>>>>> e9a4c4b (initialcommit)
    
    public static void main(String[] args) {
        int arr[]={7,3,5,9,10,2,1};
        selectionsort(arr);
        bubblesort(arr);
    }
}
