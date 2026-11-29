# 3360. Stone Removal Game

![Easy](https://img.shields.io/badge/Difficulty-Easy-00b8a3?style=flat-square) [Open on LeetCode](https://leetcode.com/problems/stone-removal-game/)

`Math` · `Simulation`

## Intuition  
The game forces a strictly decreasing sequence of removals: Alice starts with 10 stones, then Bob must take 9, Alice 8, and so on until the required count exceeds the remaining pile. Because the sequence is predetermined, the only thing that matters is whether the pile can survive each step. Simulating the process once is enough; we never need a second pass, a hash map, or recursion. This observation lets us treat the problem as a simple countdown, a classic **simulation** pattern.

## Approach  
1. **Initialize turn flag** – `isAlice = true` means the current mover is Alice.  
2. **Set the first removal amount** – `k = 10` corresponds to Alice’s mandatory first move.  
3. **Loop while a move is possible** – `while (k > 0 && n >= k)`.  
   - *Invariant*: at the start of each iteration the pile contains `n` stones, the next player must remove exactly `k` stones, and `isAlice` correctly indicates whose turn it is.  
   - Subtract the required stones: `n -= k`.  
   - Decrease the required count for the opponent: `k--`.  
   - Flip the turn flag: `isAlice = !isAlice`.  
4. **Exit condition** – The loop stops when either `k` reaches 0 (all prescribed moves have been made) or the pile is too small for the next required removal (`n < k`).  
5. **Return the winner** – After the loop, `isAlice` points to the player who would move next but cannot; therefore the previous player won. The code returns `!isAlice` to indicate Alice’s victory (`true`) or loss (`false`).  

**Edge‑case handling**:  
- If `n < 10` the loop never executes; `isAlice` stays `true`, and `!isAlice` yields `false`, correctly marking Alice’s loss.  
- When `k` becomes 0 the sequence is exhausted; the last successful move was made by the player whose turn flag was just flipped, so `!isAlice` still gives the correct winner.  
- The condition uses `>=` because a move is legal when the pile contains exactly the required number of stones.

## Dry Run  

**Input**: `n = 12`

| Iteration | n (before) | k (before) | isAlice (before) | Action                               | n (after) | k (after) | isAlice (after) | Note                         |
|-----------|------------|------------|------------------|--------------------------------------|-----------|-----------|-----------------|------------------------------|
| 1         | 12         | 10         | true             | Alice removes 10 (`n -= k`)          | 2         | 9         | false           | Bob’s turn, pile too small   |
| –         | –          | –          | –                | Loop condition fails (`n < k`)      | –         | –         | –               | Exit loop                    |

The loop ends after one iteration; `!isAlice` is `true`, so Alice wins, matching the expected result.

## Complexity  
- **Time:** O(1) – the loop runs at most 10 times because `k` starts at 10 and decrements each iteration.  
- **Space:** O(1) – only a few primitive variables (`n`, `k`, `isAlice`) are used, independent of the input size.

## Solution (Java)

```java
class Solution {
    public boolean canAliceWin(int n) {
        boolean isAlice = true;
        int k = 10;
        while(k > 0 && n >= k){
            n -= k;
            k--;
            isAlice = !isAlice;
        }
        return !isAlice;
    }
}
```

---

**Runtime** 0 ms (beats 100.0%) · **Memory** 41.4 MB (beats 54.2%)

<sub>Synced by AILeetHub on 2026-11-29.</sub>
