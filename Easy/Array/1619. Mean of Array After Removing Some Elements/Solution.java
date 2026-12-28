class Solution {
    public double trimMean(int[] arr) {

        Arrays.sort(arr);
        
        int total = 0;

        int start = arr.length / 20;
        int end = arr.length - start;

        for(int i = start; i < end; i++){
            total += arr[i];
        }

        return (double) total / (end - start);
    }
}
