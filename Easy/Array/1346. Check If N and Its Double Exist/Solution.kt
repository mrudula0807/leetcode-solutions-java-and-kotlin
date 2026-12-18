class Solution {
    fun checkIfExist(arr: IntArray): Boolean {
        
        val set = HashSet<Int>()

        for(num in arr){

            if(2 * num in set){
                return true
            }

            if(num % 2 == 0 && num / 2 in set){
                return true
            }

            set.add(num)
        }

        return false
    }
}
