public class Solution {
    public int DistanceBetweenBusStops(int[] distance, int start, int destination) {
        int a = 0;
        int b = 0;
        int l = Math.Min(start, destination);
        int h = Math.Max(start, destination);
        for(int i = 0; i < distance.Length; i++){
            if(i >= l && i < h) a += distance[i];
            else b += distance[i];
        }

        return(Math.Min(a, b));
    }
}
