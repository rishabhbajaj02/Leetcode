// Given a sorted integer array arr, two integers k and x, return the k closest integers to x in the array. The result should also be sorted in ascending order.

// An integer a is closer to x than an integer b if:

// |a - x| < |b - x|, or
// |a - x| == |b - x| and a < b
 

// Example 1:

// Input: arr = [1,2,3,4,5], k = 4, x = 3

// Output: [1,2,3,4]

// Example 2:

// Input: arr = [1,1,2,3,4,5], k = 4, x = -1

// Output: [1,1,2,3]

 

// Constraints:

// 1 <= k <= arr.length
// 1 <= arr.length <= 104
// arr is sorted in ascending order.
// -104 <= arr[i], x <= 104

class Solution {

    /**
        Firstly find the index of the value closest to x by iterating through array
        then from that index, start by checking values at left and right index using given conditions and expanding the window on that side  
     */
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        int idx = 0;
        int min = Integer.MAX_VALUE;

        for(int i = 0; i < arr.length; i++){
            if(Math.abs(x - arr[i]) < min){
                min = Math.abs(x - arr[i]);
                idx = i;
            }
        }

        List<Integer> ans = new ArrayList<>();

        int l = idx;
        int r = idx;

        while(k > 1){

            if(l - 1 < 0){
                r++;
                k--;
                continue;
            }

            if(r + 1 >= arr.length){
                l--;
                k--;
                continue;
            }

            int left = arr[l-1];
            int right = arr[r+1];

            boolean check = ( Math.abs(left - x) < Math.abs(right  - x) ) 
            || ( Math.abs(left - x) == Math.abs(right - x) && left < right );

            if(check){
                l--;
            }else{
                r++;
            }

            k--;
        }

        l = Math.max(l, 0);
        r = Math.min(r, arr.length - 1);

        for(int i = l; i <= r; i++){
            ans.add(arr[i]);
        }

        return ans;
    }
}

