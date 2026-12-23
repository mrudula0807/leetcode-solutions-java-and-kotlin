class Solution {
    fun countGoodTriplets(arr: IntArray, a: Int, b: Int, c: Int): Int {
        
        var count = 0

        for(i in arr.indices){
            for(j in i + 1 until arr.size){
                for(k in j + 1 until arr.size){

                    if(abs(arr[i] - arr[j]) > a)
                        continue
                    if(abs(arr[j] - arr[k]) > b)
                        continue
                    if(abs(arr[i] - arr[k]) > c)
                        continue
                    
                    count++
                }
            }
        }

        return count
    }
}
