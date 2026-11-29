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