package Stack;

import java.util.Stack;

public class NextSmallerElement {
    public static void nextSmallerElement(int[] arr){
        int n = arr.length;
        int[] nge = new int[n];
        Stack<Integer> st = new Stack<>();

        for(int i=0; i<n; i++)
        {
            while(!st.empty() && st.peek() >= arr[i]){
                st.pop();
            }
            if(st.empty()) {
                nge[i] = -1;
            }else{
                nge[i] = st.peek();
            }
            st.push(arr[i]);
        }
        System.out.println("\nNextSmallerElement: ");
        System.out.println();
        for(int i=0; i<nge.length; i++){
            System.out.print(nge[i] + " ");
        }
    }

    public static void main(String[] args) {
        int[] arr = {5, 7, 9, 6, 7, 4, 5, 1, 3, 7}; //{4, 5, 2, 10, 8};
        nextSmallerElement(arr);

    }
}
