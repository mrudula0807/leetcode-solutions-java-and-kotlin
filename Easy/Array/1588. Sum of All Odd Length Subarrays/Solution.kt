class Solution {
    fun sumOddLengthSubarrays(arr: IntArray): Int {
        
        var total = 0

        for(i in arr.indices){

            var sum = 0

            for(j in i until arr.size){

                val len = j - i + 1

                sum += arr[j]

                if(len % 2 != 0){
                    total += sum
                }
            }
        }

        return total
    }
}
