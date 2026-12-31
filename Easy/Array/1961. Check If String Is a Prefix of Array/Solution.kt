class Solution {
    fun isPrefixString(s: String, words: Array<String>): Boolean {
        
        var index = 0

        for(word in words){
            if(index + word.length > s.length) return false

            if(!s.startsWith(word, index)) return false

            index += word.length

            if(index == s.length) return true
        }

        return false
    }
}
