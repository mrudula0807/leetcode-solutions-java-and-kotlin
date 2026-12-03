class Solution {
    fun numberOfLines(widths: IntArray, s: String): IntArray {
        
        var lines = 1
        var width = 0

        for(c in s){

            val w = widths[c - 'a']

            if(width + w > 100){
                lines++
                width = w
            } else {
                width += w
            }
        }

        return intArrayOf(lines, width)
    }
}
