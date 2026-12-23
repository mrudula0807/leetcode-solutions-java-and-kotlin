class Solution {
    fun canMakeArithmeticProgression(arr: IntArray): Boolean {
        
        val min = arr.min()
        val max = arr.max()

        val n = arr.size

        if((max - min) % (n - 1) != 0 ){
            return false
        }

        val diff = (max - min) / (n - 1)

        if(diff == 0){
            return true
        }

        val seen = BooleanArray(n);

        for(num in arr){

            val index = (num - min) / diff

            if((num - min) % diff != 0 || seen[index]){
                return false
            }

            seen[index] = true
        }

        return true
    }
}
