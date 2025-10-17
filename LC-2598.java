//https://leetcode.com/problems/smallest-missing-non-negative-integer-after-operations/?envType=daily-question&envId=2025-10-16
class Solution {
    public int findSmallestInteger(int[] nums, int value) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int num: nums){
            int x = ((num % value) + value) % value;
            map.put(x, map.getOrDefault(x, 0) + 1);
        }

        int counter = 0;

        Integer key = counter % value;
        Integer count = map.get(key);

        while (count != null && count != 0) {
            map.put(key, count - 1);
            counter++;
            key = counter % value;
            count = map.get(key);
        }
        return counter;
    }
}