class Solution {
    public String mostCommonWord(String paragraph, String[] banned) {
        HashMap<String, Integer> freq = new HashMap<>();
        String[] words = paragraph.toLowerCase().split("\\W+");

        for(String word : words){
            freq.put(word, freq.getOrDefault(word, 0) + 1);
        }
        for(String ban : banned){
            freq.remove(ban);
        }

        return Collections.max(freq.entrySet(), Map.Entry.comparingByValue()).getKey();

    }
}