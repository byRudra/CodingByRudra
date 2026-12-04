# 3884. First Matching Character From Both Ends

![Easy](https://img.shields.io/badge/Difficulty-Easy-00b8a3?style=flat-square) [Open on LeetCode](https://leetcode.com/problems/first-matching-character-from-both-ends/)

`Two Pointers` · `String`

## Intuition  
When we compare characters that are symmetric around the centre of a string, the index on the left side always increases while the index on the right side decreases by the same amount. Therefore, after `i` steps the left pointer is at `i` and the right pointer is at `n‑i‑1`. The first time these two characters coincide we have found the smallest possible index satisfying the condition, because we are scanning from the smallest `i` upward. A naïve solution might try all pairs or store previously seen characters, which would add extra passes or memory. The single‑pass, two‑pointer observation eliminates both.

## Approach  
1. **Initialize loop variable** `i = 0`.  
2. **Loop condition** `i < s.length()`. The loop stops as soon as `i` reaches the length, guaranteeing we never access out‑of‑bounds indices.  
3. **Invariant** at the start of each iteration: `i` is the smallest index not yet examined, and the right counterpart is `s.length() - i - 1`. All indices `< i` have already been checked and did not match.  
4. **Comparison** `s.charAt(i) == s.charAt(s.length() - i - 1)`. If true, **return** `i` immediately; this is the minimal index by construction.  
5. **Increment** `i++` and repeat.  
6. **After the loop** (no early return) **return** `-1`. This covers the edge cases of an empty string (not possible by constraints) and strings where no symmetric pair matches, including both even and odd lengths. The code deliberately uses `<=`‑style logic inside the `charAt` expression (`s.length() - i - 1`) rather than a separate right‑pointer variable, which avoids off‑by‑one errors and keeps the implementation concise.

## Dry Run  
**Input:** `s = "abcacbd"` (length = 7)

| i | leftChar (`s[i]`) | rightChar (`s[7‑i‑1]`) | note |
|---|-------------------|------------------------|------|
| 0 | a                 | d                      | a ≠ d |
| 1 | b                 | b                      | match → return 1 |
| 2 | c                 | c                      | (not reached) |
| 3 | a                 | a                      | (not reached) |
| … | …                 | …                      | loop would stop after return |

The loop terminates at `i = 1` because the characters match, and the algorithm returns `1`, which is indeed the smallest index with equal symmetric characters.

## Complexity  
- **Time:** **O(n)** – the `for` loop examines each index at most once; it stops early when a match is found, but in the worst case it runs `n` iterations.  
- **Space:** **O(1)** – only a constant number of primitive variables (`i`) are used; the output integer does not count toward auxiliary space.

## Solution (Java)

```java
class Solution {
    public int firstMatchingIndex(String s) {
        for(int i = 0; i < s.length(); i++){
            if(s.charAt(i) == s.charAt(s.length() - i - 1)){
                return i;
            }
        }
        return -1;
    }
}
```

---

**Runtime** 1 ms (beats 82.5%) · **Memory** 42.8 MB (beats 76.3%)

<sub>Synced by AILeetHub on 2026-12-04.</sub>
