import java.util.Arrays;
import java.util.Scanner;
public class GopMang {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhập kích thước arr 1");
        int size1 = scanner.nextInt();
        int[] arr1 = new int[size1];
        System.out.println("Nhập kích thước arr 2");
        int size2 = scanner.nextInt();
        int[] arr2 = new int[size2];
        for (int i = 0; i < arr1.length;i++){
            System.out.print("Arr1 ["+i+"] = ");
           arr1[i] = scanner.nextInt();
        }
        for (int i = 0;i < arr2.length;i++){
            System.out.print("Arr2 ["+i+"] = ");
            arr2[i] = scanner.nextInt();
        }
        int[] arr3 = new int[arr1.length+arr2.length];
        for (int i = 0;i <arr1.length;i++){
            arr3[i]=arr1[i];
        }
        for (int i = 0;i <arr2.length;i++){
            arr3[arr1.length + i]=arr2[i];
        }
        System.out.println("arr1 là : "+ Arrays.toString(arr1));
        System.out.println("arr2 là : "+ Arrays.toString(arr2));
        System.out.println("arr3 là : "+ Arrays.toString(arr3));
    }
}
