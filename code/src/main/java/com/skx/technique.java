package com.skx;

public class technique {
    //只出现一次的数字
    public int singleNumber(int[] nums) {
        int ans = 0;
        for(int x : nums){
            ans ^= x;
        }
        return ans;
    }
    //多数元素
    public int majorityElement(int[] nums) {
        int ans = 0;
        int hp = 0;
        for (int x : nums){
            if(hp == 0){
                ans = x;
                hp = 1;
            }
            else{
                hp += x == ans ? 1 : -1;
            }
        }
        return ans;
    }
    //颜色分类
    public void sortColors(int[] nums) {
        int p0 = 0;
        int p1 = 0;
        for(int i = 0; i<nums.length; i++){

        }
    }
}
