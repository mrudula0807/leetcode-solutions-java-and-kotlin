class Solution {
    fun addToArrayForm(num: IntArray, k: Int): List<Int> {
        
        val list = mutableListOf<Int>()

        var i = num.size - 1
        var n = k

        while(i >= 0 || n > 0){

            if(i >= 0){
                n += num[i]
                i--
            }

            list.add(n % 10)
            n /= 10
        }

        list.reverse()

        return list
    }
}
