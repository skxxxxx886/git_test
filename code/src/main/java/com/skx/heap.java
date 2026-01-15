package com.skx;

import java.util.*;

public class heap {
    //数组中的第k个最大元素
    private static final Random rand = new Random();
    public int findKthLargest(int[] nums, int k) {
        int n = nums.length;
        int targetIndex = n - k;// 第 k 大元素在升序数组中的下标是 n - k
        int left = 0;
        int right = n -1;
        while(true){
            int pivotIndex  = partition(nums, left, right);
            if(pivotIndex == targetIndex){
                return nums[pivotIndex];
            }
            if(pivotIndex > targetIndex){
                right = pivotIndex -1 ;
            }
            else{
                left = pivotIndex + 1;
            }
        }
    }
    // partition：对 [left, right] 做划分
    // 整体效果：<= pivot 的在左边，>= pivot 的在右边，返回 pivot 的最终下标
    private int partition(int[] nums, int left, int right) {
        int i = left + rand.nextInt(right - left + 1);
        int pivot = nums[i];
        swap(nums,i,left); // 把 pivot 移到最左侧，方便统一处理
        i = left + 1;
        int j = right;
        while(true){
            // 找到第一个 >= pivot 的 i
            while (i <= j && nums[i] < pivot) {
                i++;
            }

            // 找到第一个 <= pivot 的 j
            while (i <= j && nums[j] > pivot) {
                j--;
            }

            if (i >= j) {
                break;
            }

            swap(nums, i, j);
            i++;
            j--;
        }
        // 3. 把 pivot 放到正确位置（与 j 交换）
        swap(nums, left, j);

        return j;  // pivot 的最终位置
    }

    // 工具函数：交换 nums[i] 和 nums[j]
    private void swap(int[] nums, int i, int j) {
        int tmp = nums[i];
        nums[i] = nums[j];
        nums[j] = tmp;
    }

    //快速排序
    public int[] sortArray(int[] nums) {
        quickSort(nums,0,nums.length-1);
        return nums;
    }

    private void quickSort(int[] nums, int left, int right) {
        boolean ordered = true;
        for (int i = left; i < right; i++) {
            if (nums[i] > nums[i + 1]) {
                ordered = false;
                break;
            }
        }
        if (ordered) {
            return;
        }

        int i = partition(nums, left, right);
        quickSort(nums, left, i - 1);
        quickSort(nums, i + 1, right);
    }

    //前k个高频元素
    public int[] topKFrequent(int[] nums, int k) {
        // 第一步：统计每个元素的出现次数
        Map<Integer,Integer> cnt = new HashMap<>();
        for(int x : nums){
            cnt.merge(x, 1, Integer::sum);// cnt[x]++
        }
        int maxCnt = Collections.max(cnt.values());
        // 第二步：把出现次数相同的元素，放到同一个桶中
        List<Integer>[] buckets = new ArrayList[maxCnt+1];

        Arrays.setAll(buckets, _ -> new ArrayList<>());
        for (Map.Entry<Integer, Integer> e : cnt.entrySet()) {
            buckets[e.getValue()].add(e.getKey());
        }


    }

}
