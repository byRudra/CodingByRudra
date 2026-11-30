// class Solution {
//     public String mostCommonWord(String paragraph, String[] banned) {
//         HashMap<String, Integer> freq = new HashMap<>();
//         String[] words = paragraph.toLowerCase().split("\\W+");

//         for(String word : words){
//             freq.put(word, freq.getOrDefault(word, 0) + 1);
//         }
//         for(String ban : banned){
//             freq.remove(ban);
//         }

//         return Collections.max(freq.entrySet(), Map.Entry.comparingByValue()).getKey();

//     }
// }

// Apparently the best solution
class Solution {
    public String mostCommonWord(String paragraph, String[] banned) {
        HashSet<String> ban = new HashSet<>(Arrays.asList(banned));
        HashMap<String, Integer> freq = new HashMap<>();

        String best = "";
        int max = 0;
        for(String word : paragraph.toLowerCase().split("\\W+")){
            if(ban.contains(word)) continue;
            freq.put(word, freq.getOrDefault(word, 0) + 1);
            if(max < freq.get(word)){
                best = word;
                max = freq.get(word);
            }
        }
        return best;
    }
}