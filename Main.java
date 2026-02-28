import java.util.Scanner;
public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter size of the Array: ");
        int size = sc.nextInt();

        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;

        System.out.println("Enter the "+ size+"elements of the array:");
        int arr[] = new int[size];
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
            int val=arr[i];
            if(val>max){
                max=val;
            }
            if(val<min){
                min=val;
            }
        }
        int span=max-min;
        System.out.println("the span of the array is : "+span);
    }
}