class Solution {
    public boolean isPrefixString(String s, String[] words) {

        int index = 0;

        for(String word : words){

            if(index + word.length() > s.length()){
                return false;
            }
            
            if(!s.startsWith(word, index)){
                return false;
            }

            index += word.length();

            if(index == s.length()){
                return true;
            }
        }

        return false;
    }
}
