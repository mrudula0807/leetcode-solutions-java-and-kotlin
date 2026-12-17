class Solution {
    fun arrayRankTransform(arr: IntArray): IntArray {
        
        val sorted = arr.distinct().sorted()
        val rank = HashMap<Int, Int>()

        for(i in sorted.indices){
            rank[sorted[i]] = i + 1
        }

        for(i in arr.indices){
            arr[i] = rank.getValue(arr[i])
        }

        return arr
    }
}
