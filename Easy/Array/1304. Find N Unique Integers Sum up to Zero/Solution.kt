class Solution {
    fun sumZero(n: Int): IntArray {
        
        val arr = IntArray(n)

        var index = 0

        for(i in 1 .. n / 2){
            arr[index++] = i
            arr[index++] = -i
        }

        if(n % 2 != 0){
            arr[index] = 0
        }

        return arr
    }
}
