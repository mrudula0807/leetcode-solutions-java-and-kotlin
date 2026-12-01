class Solution {
    fun nextGreatestLetter(letters: CharArray, target: Char): Char {
        
        var start = 0
        var end = letters.size

        while(start < end){
            
            val mid = start + (end - start) / 2

            if(letters[mid] <= target){
                start = mid + 1
            } else {
                end = mid
            }
        }

        return letters[start % letters.size]
    }
}
