class Solution {
    fun shortestToChar(s: String, c: Char): IntArray {
        
        val n = s.length
        val res = IntArray(n)

        var prev = -n

        for(i in s.indices){

            if(s[i] == c){
                prev = i
            }

            res[i] = i - prev
        }

        prev = 2 * n

        for(i in n - 1 downTo 0){

            if(s[i] == c){
                prev = i
            }

            res[i] = minOf(res[i], prev - i)
        }

        return res
    }
}
