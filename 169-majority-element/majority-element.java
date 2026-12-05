// class Solution {
//     public int majorityElement(int[] nums) {
//         int ele = -1, cnt = 0;
//         for(int i = 0; i < nums.length; i++) {
//             if(cnt == 0) {
//                 ele = nums[i];
//                 cnt++;
//             }
//             else if(nums[i] == ele) cnt++;
//             else cnt--;
//         }
//         return ele;
//     }
// }
class Solution {
    public int majorityElement(int[] nums) {
        int n = nums.length, ele = -1, cnt = 0;
        for(int i = 0; i < n; i++) {
            if(cnt == 0) {
                ele = nums[i];
                cnt = 1;
            }
            else if(nums[i] == ele) cnt++;
            else cnt--;
        }
        return ele;
    }
}