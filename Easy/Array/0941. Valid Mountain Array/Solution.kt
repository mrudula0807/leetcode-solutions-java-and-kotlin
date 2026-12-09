class Solution {
    fun validMountainArray(arr: IntArray): Boolean {
        
        val n = arr.size

        if(n < 3)
            return false

        var left = 0
        var right = n - 1

        while(left + 1 < n && arr[left] < arr[left + 1]){
            left++
        }

        while(right - 1 >= 0 && arr[right] < arr[right - 1]){
            right--
        }

        return left == right && left > 0 && right < n - 1
    }
}
