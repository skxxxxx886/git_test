package com.skx;

import java.io.LineNumberReader;
import java.util.*;

public class leetcode {
    //两数之和
    public int[] twoSum(int[] nums, int target){
        HashMap<Integer,Integer> map = new HashMap<>();
        int[] arr = new int[2];
        for(int i = 0;i<nums.length;i++){
            int complement = target - nums[i];
            if(map.containsKey(complement)){
                arr[0] = i;
                arr[1] = map.get(complement);
                return arr;
            }
            map.put(nums[i],i);
        }
        return new int[]{-1, -1};
    }


    //移动零
    public int[] moveZeroes(int[] nums){
        int slow = 0;
        for(int fast = 0; fast < nums.length; fast++){
            if(nums[fast] != 0){
                nums[slow++] = nums[fast];
            }
        }
        while(slow < nums.length){
            nums[slow++] = 0;
        }
        return nums;
    }



    //滑动窗口长度最小的子数组
    public int minSubArrayLen(int target, int[] nums) {
        int left = 0;
        int sum = 0;
        int result;
        int min = nums.length;
        for(int right = 0;right<nums.length;right++){
            sum += nums[right];
            while(sum>= target){
                result = right -left +1;
                min = Math.min(result,min);
                sum -= nums[left];
                left++;

            }
        }
        return min == Integer.MAX_VALUE ? 0 : min;
    }

    //滑动窗口无重复字符的最长字串
    public int lengthOfLongestSubstring(String s) {
        int left = 0;
        int result;
        int max = 0;
        Map<Character,Integer> map = new HashMap<>();
        for(int right = 0;right<s.length();right++){
            char sp = s.charAt(right);
            if(map.containsKey(sp)){
                left = Math.max(left, map.get(sp) + 1);
            }
            map.put(sp,right);
            result = right-left+1;
            max = Math.max(result,max);

        }
        return max;
    }

    public int lengthOfLongestSubstring1(String s) {
        int left = 0;
        int result;
        int max=0;
        Map<Character,Integer> map = new HashMap<>();
        for(int right = 0;right<s.length();right++){
            char sp = s.charAt(right);
            if (map.containsKey(sp)){
                left = Math.max(left,map.get(sp)+1);
            }
            map.put(sp,right);
            result = right - left +1;
            max = Math.max(result,max);
        }
        return max;
    }

    public int lengthOfLongestSubstring2(String s){
        char[] S = s.toCharArray();
        int[] cnt = new int[128];
        int left = 0;
        int result;
        int max = 0;
        for(int right = 0;right<s.length();right++){
            char sp = S[right];
            cnt[sp]++;
            while(cnt[sp]>1){
                cnt[S[left]]--;
                left++;
            }
            result = right-left+1;
            max = Math.max(result,max);
        }
        return max;
    }

    //螺旋矩阵
//    public int[][] generateMatrix(int n){
//        int[][] array = new int[n][n];
//        int offset = 1;
//        int loop = 1;
//        while(loop<=n/2){
//            for(int j = 0;j<)
//        }
//    }

    //盛水最多的容器
    public int maxArea(int[] height) {
        int ans = 0;
        int left = 0;
        int right = height.length-1;
        while(left<right){
            int area = (right-left)*Math.min(height[left],height[right] );
            ans = Math.max(ans,area);
            if(height[left]<height[right]){
                left++;
            }
            else{
                right--;
            }
        }
        return ans;
    }
    //三数之和
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        int n = nums.length;
        for (int i = 0; i < n-2; i++) {
            int x = nums[i];
            if(i > 0 && x == nums[i-1]) continue;//跳过重复数字作为第一个数
            if(x + nums[i+1]+nums[i+2]>0) break;//剪枝优化 1：最小可能和 > 0 → 无需继续
            if(x + nums[n-2] + nums[n-1] < 0) continue;//剪枝优化 2：最大可能和 < 0 → 当前 x 太小，继续下一个 x
            int left = i + 1;
            int right = n- 1;
            while(left<right){
                int s = x + nums[left] +nums[right];
                if(s > 0){
                    right--;
                } else if (s < 0) {
                    left++;
                }else{
                    ans.add(List.of(x, nums[left], nums[right]));
                    for(left++;left<right && nums[left] == nums[left-1];left++);
                    for(right--;right > left && nums[right] == nums[right+1];right--);
                }
            }
        }
        return ans;
    }

}
