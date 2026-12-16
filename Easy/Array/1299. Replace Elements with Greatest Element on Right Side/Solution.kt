class Solution {
    fun replaceElements(arr: IntArray): IntArray {
        
        var maxRight = -1

        for(i in arr.size - 1 downTo 0){
            val current = arr[i]
            arr[i] = maxRight
            maxRight = maxOf(maxRight, current)
        }

        return arr
    }
}
