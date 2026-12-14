class Solution {
    fun duplicateZeros(arr: IntArray): Unit {

        val n = arr.size
        var zeros = 0

        for(num in arr){
            if(num == 0)
            zeros++
        } 

        var i = n - 1
        var j = n - 1 + zeros

        while(j >= 0){
            
            if(j < n){
                arr[j] = arr[i]
            }

            if(arr[i] == 0){
                j--

                if(j < n){
                    arr[j] = arr[i]
                }
            }

            i--
            j--
        }
    }
}
