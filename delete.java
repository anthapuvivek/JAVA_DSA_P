/*public class delete {
    public static void main(String[] args){
        int arr[] = [10,20,30,40,50];
        int position = 2;
        System.out.print("orginal array:");
        for(int i=0;i<arr.length;i++){
            System.out.print("array elements"+arr[i]);
        }
        for(int i=position;i<arr.length-1;i++){
            arr[i]=arr[i+1];
        }
        System.out.println("after deletion:");
        for(int i=0;i<arr.length-1;i++){
            System.out.print("arr"+arr[i]);
        }
    }
}*/
public class delete {
    public static void main(String[] args) {

        int arr[] = {10, 20, 30, 40, 50};   // ✅ fixed
        int position = 2;

        System.out.print("Original array: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

        // delete element
        for (int i = position; i < arr.length - 1; i++) {
            arr[i] = arr[i + 1];
        }

        System.out.print("\nAfter deletion: ");
        for (int i = 0; i < arr.length - 1; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
