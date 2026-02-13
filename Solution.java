class Solution {
    public int distanceBetweenBusStops(int[] distance, int start, int destination) {
        int a = 0;
        int b = 0;
        int l = Math.min(start, destination);
        int h = Math.max(start, destination);
        for(int i = 0; i < distance.length; i++){
            if(i >= l && i < h){
                a += distance[i];
            }
            else{
                b += distance[i];
            }
        }

        return(Math.min(a, b));
    }
}
