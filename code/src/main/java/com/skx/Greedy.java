package com.skx;

import java.util.ArrayList;
import java.util.List;

public class Greedy {
    //买卖股票的最佳时机
    public int maxProfit(int[] prices) {
        int ans = 0;
        int minPrice = prices[0];
        for(int x :prices){
            ans = Math.max(ans, x -minPrice);
            minPrice = Math.min(minPrice,x);
        }
        return ans;
    }
    //跳跃游戏
    public boolean canJump(int[] nums) {
        int mx = 0;//目前为止你能跳到的最远位置
        for(int i = 0;i< nums.length;i++){
            if(i>mx){
                return false;
            }
            mx = Math.max(mx,i+nums[i]);
        }
        return true;
    }
    //跳跃游戏2
    public int jump(int[] nums) {
        int ans = 0;
        int curRight = 0; // 已建造的桥的右端点
        int nextRight = 0; // 下一座桥的右端点的最大值
        for (int i = 0; i < nums.length - 1; i++) {
            // 遍历的过程中，记录下一座桥的最远点
            nextRight = Math.max(nextRight, i + nums[i]);
            if (i == curRight) { // 无路可走，必须建桥
                curRight = nextRight; // 建桥后，最远可以到达 next_right
                ans++;
            }
        }
        return ans;
    }
    //划分字母区间
    public List<Integer> partitionLabels(String s) {
        char[] S = s.toCharArray();
        int n = S.length;
        int[] last = new int[26];
        for(int i = 0 ;i<n;i++){
            last[S[i]-'a'] = i;// 每个字母最后出现的下标
        }
        List<Integer> ans = new ArrayList<>();
        int start = 0, end = 0;
        for (int i = 0; i < n; i++) {
            end = Math.max(end, last[S[i] - 'a']); // 更新当前区间右端点的最大值
            if (end == i) { // 当前区间合并完毕
                ans.add(end - start + 1); // 区间长度加入答案
                start = i + 1; // 下一个区间的左端点
            }
        }
        return ans;
    }
}
