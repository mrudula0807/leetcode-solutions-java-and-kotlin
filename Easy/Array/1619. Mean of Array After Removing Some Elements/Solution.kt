class Solution {
    fun trimMean(arr: IntArray): Double {
        
        arr.sort()

        val start = arr.size / 20;
        val end = arr.size - start;

        var sum = 0

        for(i in start until end){
            sum += arr[i]
        }

        return sum.toDouble() / (end - start);
    }
}
