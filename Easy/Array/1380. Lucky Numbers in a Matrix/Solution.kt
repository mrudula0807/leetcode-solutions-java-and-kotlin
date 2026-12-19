class Solution {
    fun luckyNumbers(matrix: Array<IntArray>): List<Int> {
        
       val m = matrix.size
       val n = matrix[0].size

       val rowMin = IntArray(m) { Int.MAX_VALUE }
       val colMax = IntArray(n) { Int.MIN_VALUE }
       
       for(i in 0 until m){
            for(j in 0 until n){
                rowMin[i] = minOf(rowMin[i], matrix[i][j])
                colMax[j] = maxOf(colMax[j], matrix[i][j])
            }
       } 

       val res = mutableListOf<Int>()

       for(i in 0 until m){
            for(j in 0 until n){
                if(matrix[i][j] == rowMin[i] && matrix[i][j] == colMax[j]){
                    res.add(matrix[i][j])
                }
            }
       }

       return res
    }
}
