# 819. Most Common Word

![Easy](https://img.shields.io/badge/Difficulty-Easy-00b8a3?style=flat-square) [Open on LeetCode](https://leetcode.com/problems/most-common-word/)

`Array` · `Hash Table` · `String` · `Counting`

## Intuition  
The whole paragraph can be treated as a bag of case‑insensitive words once punctuation is stripped. If we can enumerate every word exactly once, a single pass that tallies frequencies is enough; we never need a second scan, a hash set for duplicates, or recursion. The key observation is that Java’s regular expression `\\W+` splits a string on any sequence of non‑word characters, yielding every word in lower case with no extra work. After building a frequency map we simply discard the banned entries and pick the entry with the highest count. This follows the classic **hash‑map counting** pattern.

## Approach  
1. **Normalize and tokenize** – `paragraph.toLowerCase().split("\\W+")` converts the whole text to lower case and splits on one or more non‑alphanumeric characters. The result `words` contains every word in the order they appear, with punctuation already removed.  
2. **Count frequencies** – Iterate `for (String word : words)`. For each `word` execute `freq.put(word, freq.getOrDefault(word, 0) + 1)`. The loop invariant: after processing the first *i* elements, `freq` stores the exact occurrence count of each of those *i* words.  
3. **Eliminate banned words** – Loop `for (String ban : banned)` and call `freq.remove(ban)`. The invariant here is that after handling the first *j* banned entries, none of those *j* words appear in `freq`. This step safely handles empty `banned` (the loop body never runs) and ignores bans that never occurred (remove is a no‑op).  
4. **Select the maximum** – `Collections.max(freq.entrySet(), Map.Entry.comparingByValue()).getKey()` scans the entry set once, keeping the entry with the largest value. Because the problem guarantees a unique answer, ties cannot occur. The method internally uses an iterator, so the scan is O(number of distinct words).  

Edge cases covered by the code:  
- A paragraph consisting of a single word (`words` length = 1) still produces a correct map.  
- All punctuation characters are treated uniformly by `\\W+`, so no off‑by‑one checks are needed.  
- The `remove` call uses the exact banned string (already lower case) to avoid case mismatches.

## Dry Run  

**Input**  
```
paragraph = "Bob hit a ball, the hit BALL flew far after it was hit."
banned    = ["hit"]
```

| Iter | `word` | `freq` after update                              | Note                              |
|------|--------|--------------------------------------------------|-----------------------------------|
| 1    | bob    | {bob=1}                                          | first occurrence                  |
| 2    | hit    | {bob=1, hit=1}                                   | count hit = 1                     |
| 3    | a      | {bob=1, hit=1, a=1}                              |                                    |
| 4    | ball   | {bob=1, hit=1, a=1, ball=1}                     |                                    |
| 5    | the    | {bob=1, hit=1, a=1, ball=1, the=1}               |                                    |
| 6    | hit    | {bob=1, hit=2, a=1, ball=1, the=1}               | hit count increments               |
| 7    | ball   | {bob=1, hit=2, a=1, ball=2, the=1}               | ball count increments               |
| 8    | flew   | {bob=1, hit=2, a=1, ball=2, the=1, flew=1}       |                                    |
| 9    | far    | {bob=1, hit=2, a=1, ball=2, the=1, flew=1, far=1}|                                    |
|10    | after  | {..., after=1}                                   |                                    |
|11    | it     | {..., it=1}                                      |                                    |
|12    | was    | {..., was=1}                                     |                                    |
|13    | hit    | {bob=1, hit=3, a=1, ball=2, the=1, …}            | final count for hit = 3           |

After the counting loop, `freq.remove("hit")` deletes the entry for *hit*. The remaining map’s largest value belongs to `"ball"` (count = 2). The max‑selection step returns `"ball"`.

## Complexity  
- **Time:** O(n + b) where *n* is the number of characters in `paragraph` (the split and single pass over `words` are linear) and *b* is `banned.length` (removal loop). The final `max` scan is O(distinct words) ≤ O(n).  
- **Space:** O(d) extra space for the hash map, where *d* is the number of distinct non‑banned words; this does not include the input strings themselves.

## Solution (Java)

```java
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
```

---

**Runtime** 15 ms (beats 52.1%) · **Memory** 43.5 MB (beats 87.2%)

<sub>Synced by AILeetHub on 2026-11-30.</sub>
