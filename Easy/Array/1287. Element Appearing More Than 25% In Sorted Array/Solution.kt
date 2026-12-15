class Solution {
    fun findSpecialInteger(arr: IntArray): Int {
        
        var count = 1
        var prev = arr[0]

        for(i in 1 until arr.size){

            if(prev == arr[i]){
                count++
            } else {
                count = 1
            }

            prev = arr[i]

            if(count > arr.size / 4){
                return arr[i]
            }    
        }

        return prev
    }
}
