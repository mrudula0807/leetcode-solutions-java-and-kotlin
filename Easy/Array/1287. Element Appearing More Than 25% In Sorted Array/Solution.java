class Solution {
    public int findSpecialInteger(int[] arr) {
        
        int count = 1;
        int prev = arr[0];

        for(int i = 1; i < arr.length; i++){
            if(prev == arr[i]){
                count++;
            } else {
                count = 1;
            } 

            prev = arr[i];

            if(count > arr.length / 4){
                break;
            }
        }

        return prev;
    }
}
