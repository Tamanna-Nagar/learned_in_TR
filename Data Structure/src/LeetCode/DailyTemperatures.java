package LeetCode;

import java.util.Stack;

public class DailyTemperatures
{
    public int[] dailyTemperatures(int[] temperatures)
    {
        int[] output = new int[temperatures.length];

        for(int i=0; i<temperatures.length; i++)
        {
            for(int j=i+1; j<temperatures.length-1; j++)
            {
                if(temperatures[j] > temperatures[i])
                {
                    output[i] = j-i;
                    break;
                }
                else
                    output[i] = 0;
            }
        }
        return output;
    }

    public int[] dailyTemperaturesStack(int[] temperatures)
    {
        Stack<Integer> stack = new Stack<Integer>();
        int[] output = new int[temperatures.length];

        for(int i=0; i<temperatures.length; i++)
        {
            while(!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()])
            {
                int pastDay = stack.pop();
                output[pastDay] = i - pastDay;
            }

            stack.push(i);
        }
        return output;
    }

    public static void main(String[] args)
    {
        DailyTemperatures obj = new DailyTemperatures();
        int[] array = new int[]{73,74,75,71,69,72,76,73};
        int[] output = obj.dailyTemperaturesStack(array);

        for(int i : output)
            System.out.print(i);
    }
}
