# 350. Intersection of Two Arrays II

![Easy](https://img.shields.io/badge/Difficulty-Easy-00b8a3?style=flat-square) [Open on LeetCode](https://leetcode.com/problems/intersection-of-two-arrays-ii/)

`Array` · `Hash Table` · `Two Pointers` · `Binary Search` · `Sorting`

## Intuition  
The core observation is that the intersection multiplicity can be captured by a per‑value counter: if we know how many times each element appears in the first array, we can consume those counts while scanning the second array. A naïve solution would sort both arrays and then merge, costing O(n log n) time and extra space for sorting, or use a nested loop leading to O(n·m). By storing frequencies in a hash map we eliminate the need for a second pass over the first array and avoid sorting altogether, achieving linear time with constant‑amortized map operations. This is the classic **hash‑map counting** pattern.

## Approach  
1. **Build frequency map** – Iterate over `nums1`. For each `num`, execute `freq.put(num, freq.getOrDefault(num, 0) + 1)`. After this loop `freq[x]` equals the number of unused occurrences of `x` that can still be matched.  
2. **Collect intersection** – Iterate over `nums2`. For each `num` the loop checks `freq.getOrDefault(num, 0) > 0`.  
   * **Exit condition**: the loop finishes when all elements of `nums2` have been examined.  
   * **Invariant**: at the start of each iteration `freq` holds the remaining matchable count for every value seen so far in `nums1`.  
   * If the invariant holds and the count is positive, `result.add(num)` records a valid intersection element, then `freq.put(num, freq.get(num) - 1)` decrements the available count.  
3. **Convert to array** – `result.stream().mapToInt(i -> i).toArray()` builds the required `int[]`. The conversion respects the order of discovery but the problem allows any order.  

Edge‑case handling:  
* Empty or single‑element inputs are safely processed because the first loop creates an empty map and the second loop simply never adds anything.  
* Duplicate values are correctly handled by the decrement step, preventing over‑counting.  
* The check uses `> 0` (not `>= 0`) because a zero count means no remaining matchable copies.  

## Dry Run  

**Input**  
`nums1 = [1,2,2,1]`  
`nums2 = [2,2]`

| Iter | `num` (from nums2) | `freq.getOrDefault(num,0)` before | Action                               | `freq` after change | Note                         |
|------|-------------------|-----------------------------------|--------------------------------------|----------------------|------------------------------|
| 1    | 2                 | 2                                 | add 2 to result, decrement count     | freq[2] = 1          | first match found            |
| 2    | 2                 | 1                                 | add 2 to result, decrement count     | freq[2] = 0          | second match found           |

After the loop `result = [2, 2]`, which is exactly the multiset intersection because both arrays contain two copies of 2 and no other common elements.

## Complexity  
- **Time:** O(n + m) – the first loop runs `n = nums1.length` times, the second loop runs `m = nums2.length` times, and each map operation is O(1) on average.  
- **Space:** O(u) – the hash map stores at most `u` distinct values from `nums1` (≤ n), and the result list holds at most `min(n, m)` elements; auxiliary space beyond the output is linear in the number of unique keys.

## Solution (Java)

```java
class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        HashMap <Integer, Integer> freq = new HashMap<>();
        ArrayList<Integer> result = new ArrayList<>();

        for(int num : nums1)
            freq.put(num, freq.getOrDefault(num, 0)  + 1);
        for(int num : nums2){
            if(freq.getOrDefault(num, 0) > 0){
                result.add(num);
                freq.put(num, freq.get(num) - 1);
            }
        }

        return result.stream().mapToInt(i -> i).toArray();

    }
}
```

---

**Runtime** 6 ms (beats 33.5%) · **Memory** 44.8 MB (beats 45.0%)

<sub>Synced by AILeetHub on 2026-11-29.</sub>
