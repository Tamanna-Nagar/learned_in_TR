package GeeksForGeeks;

public class Series {

    // arithmetic progression(AP) series
    public static void APSeries(int a1, int a2, int n)
    {
        int gap = a2-a1;
        int i=3;
        /*int answer = a2+gap;
        for(i=4; i<=n; i++)
        {
            answer = answer + gap;
        }
        System.out.print(answer);*/

        //Apply the AP formula: a_n = a1 + (n - 1) * d(difference)
        int nthTerm = a1 + (n - 1) * gap;
        System.out.println(nthTerm);
    }

    // geometric progression GP series
    public static void GPSeries(int a1, int ratio, int n)
    {
        double nthTerm = a1 * Math.pow(ratio, n-1);
        System.out.println(nthTerm);
    }

    public static void main(String[] args) {
        Series s = new Series();
        APSeries(10, 20, 2);

        GPSeries(4, 3, 3);
    }
}
