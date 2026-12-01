class Solution {
    public int findShortestSubArray(int[] nums) {
        
        Map<Integer, int[]> map = new HashMap<>();
        
        int degree = 0;
        int minLength = Integer.MAX_VALUE;

        for(int i = 0; i < nums.length; i++){

            int num = nums[i];

            if(!map.containsKey(num)){
                map.put(num, new int[] {1, i, i});
            } else {
                int[] data = map.get(num);
                data[0]++;
                data[2] = i;
            }

            int[] data = map.get(num);
            int freq = data[0];

            if(freq > degree){
                degree = freq;
                minLength = data[2] - data[1] + 1;
            } else if(freq == degree){
                minLength = Math.min(minLength, data[2] - data[1] + 1);
            }
        }

        return minLength;
    }
}
