package com.skx;

public class Solution1 {

    // ✅静态内部类（可以直接 new）
    static class Solution {

        //二分查找
        public int search(int[] nums, int target) {
            if(target<nums[0] || target > (nums.length-1)){
                return -1;
            }
            int left = 0,right = nums.length-1;
            while(left<=right){
                int mid = (right -left) >> 1;
                if(nums[mid] == target){
                    return mid;
                } else if (nums[mid]>target) {//说明在左边范围内
                    right = mid - 1;
                }
                else{
                    left = mid + 1;
                }
            }
            return -1;
        }

        //移除元素
        public int remove1(int[] nums,int val){
            int size = nums.length;
            for (int i=0;i<size;i++){
                if(nums[i]==val){
                    for(int j=i;j<size-1;j++){
                        nums[j] = nums[j+1];
                                            }
                    i--;
                    size--;
                }
            }
            return size;
        }
        //快慢指针
        public int remove2(int[] nums,int val){
            int slow = 0;
            for (int fast = 0; fast<nums.length;fast++){
                if(nums[fast] != val){
                    nums[slow] = nums[fast];
                    slow ++;
                }
            }
            return slow;
        }

        //有序数组的平方
        public int[] sortedSquares(int[] nums){
            for(int i = 0;i<nums.length;i++){
                nums[i] = nums[i] * nums[i];
            }
            int min = nums[0];
            for(int i = 0;i<nums.length;i++){
                for(int j =0;j<nums.length-1-i;j++){
                    if(nums[j]>nums[j+1]){
                        int temp = nums[j];
                        nums[j] = nums[j+1];
                        nums[j+1] = temp;
                    }
                }
            }
            return nums;
        }
        //双向指针
        public int[] sortedSquares2(int[] nums){
            int size = nums.length;
            int[] result = new int[size];

            for(int i = 0,j = nums.length-1;i<=j;){
                if(Math.abs(nums[i])>=Math.abs(nums[j])){
                    result[size-1] = nums[i] *nums[i];
                    i++;
                    size--;
                }
                else{
                    result[size-1] = nums[j] *nums[j];
                    j--;
                    size--;
                }
            }
            return result;
        }

        //长度最小的子数组
        public int minSubArrayLen(int s, int[] nums){
            
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution(); // ✅ 直接 new

        int[] nums = {1, 3, 5, 7, 9, 11};
        int target = 7;

        int index = s.search(nums, target);
        System.out.println("target index = " + index);
    }
}
