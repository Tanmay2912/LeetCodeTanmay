// class Solution {
//     public int findMaxConsecutiveOnes(int[] nums) {
//         int cnt = 0, ans = 0;
//         for(int i = 0; i < nums.length; i++) {
//             if(nums[i] == 1) { 
//                 cnt++;
//                 ans = Math.max(cnt, ans);
//             }
//             else cnt = 0;
//         }
//         return ans;
//     }
// }
class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int high = 0, low = 0, ans = 0;
        while(high < nums.length) {
            if(nums[high] == 0) {
                low = high+1;
            }
            ans = Math.max(ans, high-low+1);
            high++;
        }
        return ans;
    }
}