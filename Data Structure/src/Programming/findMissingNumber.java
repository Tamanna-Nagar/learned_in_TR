package Programming;

public class findMissingNumber {
    public static void main(String[] args) {
        int[] array = new int[100];
        int missingNumber = 42;
        int index=0;
        // Fill the array with numbers from 1 to 100, skipping the missing number
        for(int i=1;i<=100; i++)
        {
            if(i != missingNumber)
            {
                array[index] = i;
                index++;
            }
        }

        // The array should now contain numbers from 1 to 100, except for the missing number
        int expectedSum = (100 * (100 + 1)) / 2; // Sum of first 100 natural numbers
        int actualSum = 0;

        for(int num : array){
            actualSum = actualSum + num;
        }

        int missingNum = expectedSum - actualSum;
        System.out.println(missingNum);
    }
}
