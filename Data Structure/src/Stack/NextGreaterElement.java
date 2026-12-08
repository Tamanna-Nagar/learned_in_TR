package Stack;

import java.util.Stack;

public class NextGreaterElement {
    public static void nextGreaterElement(int[] arr){
        int[] nge = new int[arr.length];
        Stack<Integer> st = new Stack<>();

        for(int i= arr.length-1; i>=0; i--){
            while(!st.empty() && st.peek() <= arr[i]){
                st.pop();
            }
            if(st.empty()){
                nge[i] = -1;
            }
            else{
                nge[i] = st.peek();
                //nge.add(st.peek());
            }
            st.push(arr[i]);
        }
        System.out.print("nextGreaterElement");
        System.out.println();
        for(int i=0; i<nge.length; i++){
            System.out.print(nge[i] + " ");
        }
    }

    public static void circularNextGreaterElement(int[] arr){
        int n = arr.length;
        int[] nge = new int[n];
        Stack<Integer> st = new Stack<>();

        for(int i=2*n-1; i>=0; i--){
            while(!st.empty() && st.peek() <= arr[i % n]){
                st.pop();
            }
            if(i < n){
                nge[i] = st.empty() ? -1 : st.peek();
            }
            st.push(arr[i % n]);
        }
        System.out.println("\ncircularNextGreaterElement: ");
        System.out.println();
        for(int i=0; i<nge.length; i++){
            System.out.print(nge[i] + " ");
        }
    }


    public static void main(String[] args) {
        int[] arr = {4, 5, 2, 10, 8}; //;
        nextGreaterElement(arr);
        circularNextGreaterElement(arr);
    }
}
