class Solution {
    fun countCharacters(words: Array<String>, chars: String): Int {
        
        val avl = IntArray(26)

        for(c in chars){
            avl[c - 'a']++
        }

        var length = 0

        for(word in words){

            var valid = true    
            val freq = IntArray(26)

            for(c in word){

                val index = c - 'a'
                freq[index]++

                if(freq[index] > avl[index]){
                    valid = false
                    break
                }
            }

            if(valid){
                length += word.length
            }
        }

        return length
    }
}
