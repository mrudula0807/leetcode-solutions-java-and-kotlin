class Solution {
    public int countCharacters(String[] words, String chars) {
        
        int[] avl = new int[26];

        for(char c : chars.toCharArray()){
            avl[c - 'a']++; 
        }

        int length = 0;

        for(String word : words){

            int[] freq = new int[26];
            boolean valid = true;

            for(char c : word.toCharArray()){

                int index = c - 'a';
                freq[index]++;

                if(freq[index] > avl[index]){
                    valid = false;
                    break;
                }
            }

            if(valid){
                length += word.length();
            }
        }

        return length;
    }
}
