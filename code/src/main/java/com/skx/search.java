package com.skx;

public class search {
    //搜索插入位置
    public int searchInsert(int[] nums, int target) {
        return lowerBound(nums,target);
    }

    private int lowerBound(int[] nums, int target) {
        int left = 0;
        int right = nums.length-1;
        while(left<=right){
            int mid = left + (right - left)/2;
            if(nums[mid] < target){
                left = mid + 1;
            }
            else{
                right = mid -1;
            }
        }
        return left;
    }
    //搜索二维矩阵
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length;
        int n = matrix[0].length;
        int left = 0;
        int right = m*n-1;
        while(left<=right){
            int mid = left + (right - left)/2;
            int x = matrix[mid / n][mid % n];
            if(x == target){
                return true;
            }
            if(x<target){
                left = mid + 1;
            }
            else{
                right = mid - 1;
            }
        }
        return false;
    }
    //在排序数组中查找元素的第一个和最后一个位置
    public int[] searchRange(int[] nums, int target) {
        int start = lowerBound(nums,target);
        if (start == nums.length || nums[start] != target) {
            return new int[]{-1, -1}; // nums 中没有 target
        }
        int end = lowerBound(nums,target+1) -1;
        return new int[]{start,end};//找出第一个大于 target 的数字所在位置，再往左退一步，就是 target 的最后一次出现的位置。
    }

    //搜索旋转排序数组
    public int search(int[] nums, int target) {
        int n = nums.length;
        int p = findMin(nums);
        // target 是否在右半段 [p, n-1]
        if (target >= nums[p] && target <= nums[n - 1]) {
            return binarySearch(nums, p, n - 1, target);
        }
        // 否则在左半段 [0, p-1]
        return binarySearch(nums, 0, p - 1, target);

    }

    private int findMin(int[] nums) {
        int left = 0;
        int right = nums.length -1;
        while(left<right){
            int mid = left + (right - left)/2;
            if (nums[mid] < nums[right]) {
                // 最小值一定在 [left, mid]
                right = mid;
            } else {
                // 最小值一定在 [mid+1, right]
                left = mid + 1;
            }
        }
        return  left;
    }
    private int binarySearch(int[] nums, int left, int right, int target) {
        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                return mid;
            }
            if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }

    //搜索旋转排序数组中的最小值
    public int findMinRotate(int[] nums) {
        int n = nums.length;
        int left = 0;
        int right = n -1;
        while(left<right){
            int mid = left + (right - left) / 2;
            if(nums[mid] <= nums[right]){
                // mid 落在右半段（包含最小值）
                right = mid;// 保留 mid
            }
            else{
                left = mid + 1;// mid 落在左半段（不包含最小值）
            }
        }
        return nums[left];
    }

}
