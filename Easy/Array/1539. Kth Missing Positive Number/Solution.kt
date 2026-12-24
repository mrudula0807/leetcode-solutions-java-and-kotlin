class Solution {
    fun findKthPositive(arr: IntArray, k: Int): Int {
        
        var left = 0
        var right = arr.size

        while(left < right){

            val mid = left + (right - left) / 2
            val missing = arr[mid] - (mid + 1)

            if(missing < k){
                left = mid + 1
            } else {
                right = mid
            }
        }        

        return left + k
    }
}
