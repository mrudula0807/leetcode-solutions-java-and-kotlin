class Solution {
    public double average(int[] salary) {
        
        int n = salary.length - 2;

        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        int sum = 0;

        for(int value : salary){
            sum += value;
            min = Math.min(min, value);
            max = Math.max(max, value);
        }

        sum -= min;
        sum -= max;

        return (double) sum / n;
    }
}
