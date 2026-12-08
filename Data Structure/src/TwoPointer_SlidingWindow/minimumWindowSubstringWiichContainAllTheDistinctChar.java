package TwoPointer_SlidingWindow;

public class minimumWindowSubstringWiichContainAllTheDistinctChar {

    public static String minimumWindowSubstring(String str, String t)
    {
        int l=0, r=0, count=0, minLength=Integer.MAX_VALUE, n=str.length(), m=t.length(), sindex=-1;
        int[] hash = new int[256]; // Assuming ASCII characters

        for(int i=0 ; i<m ; i++)
        {
            hash[t.charAt(i)]++;
        }
        while (r < n)
        {
            if(hash[str.charAt(r)] > 0)
            {
                count++;
            }
            hash[str.charAt(r)]--;

            while(count == m)
            {
                if(r - l + 1 < minLength)
                {
                    minLength = r - l + 1;
                    sindex = l;
                }
                hash[str.charAt(l)]--;
                if(hash[str.charAt(l)] > 0)
                {
                    count--;
                }
                l++;
            }
            r++;
        }

        return sindex== -1 ? "" : str.substring(sindex, minLength);
    }
    public static void main(String[] args) {
        String s = "DDAAABBCA";
        String t = "ABC";
        System.out.println(minimumWindowSubstring(s, t));
    }
}
