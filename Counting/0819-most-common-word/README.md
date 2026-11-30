# 819. Most Common Word

![Easy](https://img.shields.io/badge/Difficulty-Easy-00b8a3?style=flat-square) [Open on LeetCode](https://leetcode.com/problems/most-common-word/)

`Array` · `Hash Table` · `String` · `Counting`

## Intuition  
The paragraph can be treated as a stream of lower‑cased tokens separated by any non‑letter character. While scanning this stream once, we can keep two pieces of state: a frequency map for the words we have seen (excluding the banned ones) and the word that currently has the highest count. The naive solution would first build a full frequency table, then iterate over it a second time to discard banned entries and finally pick the maximum – three passes over the data. By maintaining the maximum **as we insert** each word, the extra pass disappears. This is the classic *single‑pass hash‑map with running maximum* pattern.

## Approach  
1. **Build a banned‑lookup set**  
   ```java
   HashSet<String> ban = new HashSet<>(Arrays.asList(banned));
   ```  
   The set gives O(1) containment checks for every token.  

2. **Prepare mutable containers**  
   ```java
   HashMap<String, Integer> freq = new HashMap<>();
   String best = "";
   int max = 0;
   ```  
   `freq` will store counts only for non‑banned words; `best` and `max` remember the current answer.  

3. **Iterate over every word** produced by  
   ```java
   paragraph.toLowerCase().split("\\W+")
   ```  
   *Exit condition*: the enhanced for‑loop terminates when the array returned by `split` is exhausted.  

   *Loop invariant*: after processing the i‑th token, `freq` contains the exact frequencies of all non‑banned words seen so far, and `best`/`max` represent the word with the greatest frequency among them.  

4. **Skip banned words**  
   ```java
   if (ban.contains(word)) continue;
   ```  
   This guard prevents any banned token from entering `freq` or affecting the running maximum.  

5. **Update the frequency map**  
   ```java
   freq.put(word, freq.getOrDefault(word, 0) + 1);
   ```  
   The `getOrDefault` call safely handles the first occurrence of a word.  

6. **Refresh the running maximum**  
   ```java
   if (max < freq.get(word)) {
       best = word;
       max = freq.get(word);
   }
   ```  
   The comparison uses `<` (not `<=`) so that ties are resolved by the first word that reaches the highest count, which matches the problem’s “unique answer” guarantee.  

7. **Return the stored answer**  
   ```java
   return best;
   ```

Edge considerations handled by the code:  
- Empty or single‑word paragraphs still produce a non‑empty array from `split`, so the loop runs at least once.  
- All punctuation is stripped by the `\\W+` regex, guaranteeing only alphabetic tokens.  
- The algorithm is case‑insensitive because `toLowerCase()` is applied before splitting.

## Dry Run  

**Input**  
`paragraph = "Bob hit a ball, the hit BALL flew far after it was hit."`  
`banned = ["hit"]`

| iter | word   | freq (non‑banned) after update | max | best | note                              |
|------|--------|--------------------------------|-----|------|-----------------------------------|
| 1    | bob    | {bob=1}                        | 1   | bob  | first word becomes best           |
| 2    | hit    | – (skipped, banned)            | 1   | bob  | banned word ignored               |
| 3    | a      | {bob=1, a=1}                   | 1   | bob  | tie – keep existing best          |
| 4    | ball   | {bob=1, a=1, ball=1}           | 1   | bob  | tie – keep existing best          |
| 5    | the    | {bob=1, a=1, ball=1, the=1}    | 1   | bob  | tie – keep existing best          |
| 6    | hit    | – (skipped)                    | 1   | bob  | banned again                      |
| 7    | ball   | {bob=1, a=1, ball=2, the=1}    | 2   | ball | ball overtakes bob                |
| 8    | flew   | {bob=1, a=1, ball=2, the=1, flew=1}|2| ball | no change                         |
| …    | …      | …                              | …   | …    | remaining tokens never exceed 2   |

After the final token, `best` is `"ball"` with `max = 2`, which is the required answer.

## Complexity  
- **Time:** O(N + B) – the paragraph is split into N words, each processed once; building the banned set costs O(B) where B = `banned.length`.  
- **Space:** O(U + B) – `freq` stores at most U distinct non‑banned words, and `ban` holds B banned entries; the output string itself is not counted.

## Solution (Java)

```java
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
```

---

**Runtime** 13 ms (beats 73.7%) · **Memory** 43.6 MB (beats 81.0%)

<sub>Synced by AILeetHub on 2026-11-30.</sub>
