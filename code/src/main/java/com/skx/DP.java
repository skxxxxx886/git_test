package com.skx;

import java.util.ArrayList;
import java.util.List;

public class DP {
    //爬楼梯
    public int climbStairs(int n) {
        int[] f = new int[n+1];
        f[0]=f[1] = 1;
        for(int i = 2;i<=n;i++){
            f[i] = f[i - 1] + f[i - 2];
        }
        return f[n];
    }
    //杨辉三角
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> c = new ArrayList<>(numRows); // 预分配空间
        c.add(List.of(1));
        for(int i = 1; i < numRows; i++){
            List<Integer> row = new ArrayList<>(i+1);
            row.add(1);
            for(int j = 1; j < i; j++){
                row.add(c.get(i - 1).get(j - 1) + c.get(i - 1).get(j));
            }
            row.add(1);
            c.add(row);
        }
        return c;
    }
    //打家劫舍
    public int rob(int[] nums) {
        int n = nums.length;
        int[] f = new int[n+2];
        for (int i = 0; i < n; i++) {
            f[i+2] = Math.max(f[i+1],f[i]+nums[i] );
        }
        return f[n+1];
    }

    //完全平方数
    public int numSquares(int n) {
        int max = Integer.MAX_VALUE;
        int[] dp = new int[n+1];
        for(int j = 0;j < dp.length;j++){
            dp[j] = max;
        }
        dp[0] = 0;
        for(int i = 1; i * i <= n; i++){
            for(int j = i * i; j <= n; j++){
                if(dp[j-i*i] != max){
                    dp[j] = Math.min(dp[j],dp[j-i*i]+1 );
                }
            }
        }
        return dp[n];
    }

    //零钱兑换
    public int coinChange(int[] coins, int amount) {
        int max = Integer.MAX_VALUE;
        int[] dp = new int[amount+1];
        for(int j = 0;j < dp.length;j++){
            dp[j] = max;
        }
        //当金额为0时需要的硬币数目为0
        dp[0] = 0;
        for(int i = 0; i <coins.length; i++){
            for(int j = coins[i]; j <= amount;j++){
                if(dp[j-coins[i]] != max){
                    dp[j] = Math.min(dp[j],dp[j-coins[i]]+1 );
                }
            }
        }
        return dp[amount] == max ? -1 : dp[amount];
    }

    //分割等和子集 01背包
    public boolean canPartition(int[] nums) {
        int s = 0;
        for(int num : nums){
            s+=num;
        }
        if(s % 2 != 0){
            return false;
        }
        int target = s/2;
        int len = nums.length;
        // 创建二维状态数组，行：物品索引，列：容量（包括 0）
        /*
        dp[i][j]表示从数组的 [0, i] 这个子区间内挑选一些正整数
          每个数只能用一次，使得这些数的和恰好等于 j。
        */
        boolean[][] dp = new boolean[len][target + 1]; //0-j个。j下标+1
        if (nums[0] <= target) {
            dp[0][nums[0]] = true;//只初始化了一个值
        }
        for(int i = 1; i < len; i++){//前面处理了i=0时
            for(int j = 0; j <= target; j++){//j：0-target
                dp[i][j] = dp[i - 1][j];
                //如果某个物品单独的重量恰好就等于背包的重量，那么也是满足dp数组的定义的
                if (nums[i] == j) {
                    dp[i][j] = true;
                    continue;
                }
                //如果某个物品的重量小于j，那就可以看该物品是否放入背包
                //dp[i - 1][j]表示该物品不放入背包，如果在 [0, i - 1] 这个子区间内已经有一部分元素，使得它们的和为 j ，那么 dp[i][j] = true；
                //dp[i - 1][j - nums[i]]表示该物品放入背包。如果在 [0, i - 1] 这个子区间内就得找到一部分元素，使得它们的和为 j - nums[i]。
                if (nums[i] < j) {
                    dp[i][j] = dp[i - 1][j] || dp[i - 1][j - nums[i]];//选或不选，只要任意一种凑出来即为成功
                }
            }
        }
        return dp[len - 1][target];//行数：0——len-1共len个，最后一行为len-1
    }
    //单词拆分
    public boolean wordBreak(String s, List<String> wordDict) {
        boolean[] dp = new boolean[s.length()+1];
        dp[0] = true;
        for(int i = 1; i <= s.length(); i++){
            for(String word:wordDict){
                int len = word.length();
                if (i >= len && dp[i - len] && word.equals(s.substring(i - len, i))) {
                    dp[i] = true;
                    break;
                }
            }
        }
        return dp[s.length()];
    }
}
