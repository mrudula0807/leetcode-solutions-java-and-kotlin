class Solution {
    fun numSpecial(mat: Array<IntArray>): Int {
        
        val m = mat.size
        val n = mat[0].size

        val rowCount = IntArray(m)
        val colCount = IntArray(n)

        for(i in 0 until m){
            for(j in 0 until n){
                if(mat[i][j] == 1){
                    rowCount[i]++
                    colCount[j]++
                }
            }
        }

        var count = 0

        for(i in 0 until m){
            for(j in 0 until n){
                if(mat[i][j] == 1 && rowCount[i] == 1 && colCount[j] == 1){
                    count++
                }
            }
        }

        return count
    }
}
