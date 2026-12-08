public class ArrayReference {
    public static void main(String[] args) {
        int[] arr1 = new int[3];
        int arr2[] = new int[3];

        int[] arr3 = new int[]{1,5,6};
        int arr4[] = new int[]{1,5,6};

        int arr5[] = {1,5,6};

        arr1[0] = 40;
        arr2[0]=arr1[0];


        arr1 = arr3; // arr1 is now pointing to arr3
        int arr6[][] = new int[2][3]; // where 2 is the number of rows and 3 is the number of columns
    }
}

// Array is a reference type in Java. It can hold multiple values of same data type.
// Array is an object in Java. It is a collection of similar type of elements. It is a fixed size data structure. Once we create an array, we can't change it's size.

