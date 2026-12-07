class Solution {
    fun hasGroupsSizeX(deck: IntArray): Boolean {
        
        val map = hashMapOf<Int, Int>()

        for(card in deck){
            map.put(card, map.getOrDefault(card, 0) + 1)
        }

        var gcd = 0

        for(freq in map.values){
            gcd = findGCD(gcd, freq)
        }

        return gcd > 1
    }

    private fun findGCD(first : Int, second : Int) : Int {

        var a = first
        var b = second
        
        while(b != 0){
            val temp = b
            b = a % b
            a = temp
        }

        return a
    }
}
