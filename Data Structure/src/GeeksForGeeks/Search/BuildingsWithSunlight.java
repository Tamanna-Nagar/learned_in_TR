package GeeksForGeeks.Search;

public class BuildingsWithSunlight
{
    public static void countBuildingWithSunlights()
    {
        int[] array = {6, 2, 8, 4, 11, 13};
        int count=1; // as first bulding will always get sunlight;
        int maxHeight = array[0];

        for(int i=1; i<array.length; i++)
        {
            if(array[i] >= maxHeight)
            {
                count = count + 1;
                maxHeight = array[i];
            }
        }
        System.out.println(count);
    }

    public static void main(String[] args) {
        countBuildingWithSunlights();
    }
}
