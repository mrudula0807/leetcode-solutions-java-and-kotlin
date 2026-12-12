class Solution {
    public int distanceBetweenBusStops(int[] distance, int start, int destination) {
        
        int clockwise = 0;
        int total = 0;

        int left = Math.min(start, destination);
        int right = Math.max(start, destination);

        for(int i = 0; i < distance.length; i++){

            total += distance[i];

            if(i >= left && i < right){
                 clockwise += distance[i];       
            }
        }

        return Math.min(clockwise, total - clockwise);
    }
}
