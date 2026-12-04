class Solution {
    public String mostCommonWord(String paragraph, String[] banned) {
        
        Map<String, Integer> map = new HashMap<>();
        Set<String> set = new HashSet<>();

        for(String word : banned){
            set.add(word);
        }

        int max = 0;
        String res = "";

        for(String word : paragraph.replaceAll("\\p{Punct}", " ")
            .toLowerCase()
            .split("\\s+")){
    
            if(word.isEmpty() || set.contains(word)){
                continue;
            }
        
            int count = map.getOrDefault(word, 0) + 1;
            map.put(word, count);

            if(count > max){
                max = count;
                res = word;
            }
        }

        return res;
    }
}
