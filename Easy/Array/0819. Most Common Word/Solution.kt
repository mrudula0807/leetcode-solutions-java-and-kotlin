class Solution {
    fun mostCommonWord(paragraph: String, banned: Array<String>): String {
        
        val map = HashMap<String, Int>()
        val set = banned.toSet()

        var max = 0
        var res = ""

        val words = paragraph
            .lowercase()
            .replace(Regex("\\p{Punct}"), " ")
            .split(Regex("\\s+"))

        for(word in words) {

            if(word.isEmpty() || word in set){
                continue
            }

            val count = map.getOrDefault(word, 0) + 1
            map[word] = count

            if(count > max){
                max = count
                res = word
            }
        }

        return res
    }
}
