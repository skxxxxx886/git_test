package com.skx;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class backtrack {
    //组合
    List<List<Integer>> result = new ArrayList<>();
    LinkedList<Integer> path = new LinkedList<>();
    public List<List<Integer>> combine(int n, int k) {
        int startIndex = 1;
        combineHelper(n,k,startIndex);
        return result;
    }

    private void combineHelper(int n, int k, int startIndex) {
        if(path.size() == k){
            result.add(new ArrayList<>(path));
            return;
        }
        for(int i = startIndex; i <= n - (k - path.size()) + 1;i++){
//      for(int i = startIndex; i <= n ;i++){
            path.add(i);
            combineHelper(n,k,i+1);
            path.removeLast();
        }
    }
    //全排列
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> path = Arrays.asList(new Integer[nums.length]); // 所有排列的长度都是一样的 n
//        Integer[] arr = new Integer[nums.length]; // [null, null, null, ...] 等价于
//        List<Integer> path = Arrays.asList(arr);


        boolean[] onpath = new boolean[nums.length];
        dfs(0,nums,ans,path,onpath);
        return ans;
    }

    private void dfs(int i, int[] nums, List<List<Integer>> ans, List<Integer> path, boolean[] onpath) {
        if(i == nums.length){
            ans.add(new ArrayList<>(path));
            return;
        }
        for(int j = 0;j < nums.length; j++){
            if(!onpath[j]){
                path.set(i,nums[j]);
                onpath[j] = true;
                dfs(i+1,nums,ans,path,onpath);
                onpath[j] = false;
            }
        }
    }
    //子集
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        sub_dfs(0,nums,path,result);
        return result;
    }

    private void sub_dfs(int i, int[] nums, List<Integer> path, List<List<Integer>> result) {
        if(i == nums.length){
            result.add(new ArrayList<>(path));
            return;
        }
        // 不选 nums[i]
        sub_dfs(i + 1, nums, path, result);

//        选 nums[i]
        path.add(nums[i]);
        sub_dfs(i + 1, nums, path, result);
        path.remove(path.size()-1);//linkedlist  path.removeLast()

    }
    //电话号码的字母组合
    private static final String[] MAPPING =
            new String[]{"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};

    public List<String> letterCombinations(String digits) {
        int n = digits.length();
        if(n == 0){
            return List.of();
        }
        List<String> ans = new ArrayList<>();
        char[] path = new char[n]; // 注意 path 长度一开始就是 n
        letter_dfs(0, ans, path, digits.toCharArray());
        return ans;
    }

    private void letter_dfs(int i, List<String> ans, char[] path, char[] digits) {
        if(i == digits.length){
            ans.add(new String(path));
            return;
        }
        String letters = MAPPING[digits[i] - '0'];
        for(char c : letters.toCharArray()){
            path[i] = c;//直接覆盖
            letter_dfs(i+1, ans, path, digits);
        }
    }

    //组合总和
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        com_dfs(0, target, candidates, ans, path);
        return ans;

    }

    private void com_dfs(int i, int left, int[] candidates, List<List<Integer>> ans, List<Integer> path) {
        if(left == 0){
            ans.add(new ArrayList<>(path));
            return;
        }
        if(i == candidates.length || left<0){//已经没有更多数字可以选了，索引越界了。/说明选得太多，总和超过了 target。
            return;
        }
        // 不选
        com_dfs(i + 1, left, candidates, ans, path);
        //选
        // 选
        path.add(candidates[i]);
        com_dfs(i, left - candidates[i], candidates, ans, path);
        path.remove(path.size() - 1); // 恢复现场
    }

    //括号生成
    public List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();
        char[] path = new char[n * 2]; // 所有括号长度都是一样的 2n
        gen_dfs(0, 0, n, path, ans); // 一开始没有填括号
        return ans;
    }

    // 目前填了 left 个左括号，right 个右括号
    private void gen_dfs(int left, int right, int n, char[] path, List<String> ans) {
        if(right==n){
            ans.add(new String(path));
            return;
        }
        if(left < n ){//可以填左括号
            path[left+right] = '(';//表示“当前要填的是第几个位置”。
            gen_dfs(left + 1, right, n, path, ans);
        }
        if (right < left) { // 可以填右括号
            path[left + right] = ')'; // 在当前位置写上 ')'
            gen_dfs(left, right + 1, n, path, ans);
        }
    }
    //单词搜索
    private static final int[][] DIRS = {{0, -1}, {0, 1}, {-1, 0}, {1, 0}};//代表四个方向
    public boolean exist(char[][] board, String word) {
        char[] w = word.toCharArray();
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (exist_dfs(i, j, 0, board, w)) {
                    return true; // 搜到了！
                }
            }
        }
        return false; // 没搜到
    }
//现在站在 (i, j) 这个格子上，已经成功匹配到了 word[0..k-1],正在检查 board[i][j] 能不能作为 word[k]，如果可以，就继续往上下左右走匹配 word[k+1]。”
    private boolean exist_dfs(int i, int j, int k, char[][] board, char[] word) {//(i, j)：当前所在的格子坐标,k：当前要匹配 word[k] 这个字符
        if (board[i][j] != word[k]) { // 匹配失败
            return false;
        }
        if (k == word.length - 1) { // 匹配成功！
            return true;
        }
        board[i][j] = 0; // 标记访问过
        for (int[] d : DIRS) {//向四个方向继续搜索d[0], d[1] 就是「行的变化」「列的变化」：
            int x = i + d[0];
            int y = j + d[1]; // 相邻格子
            if (0 <= x && x < board.length &&//有没有超出棋盘的上下边界
                    0 <= y && y < board[x].length &&
                    exist_dfs(x, y, k + 1, board, word)) {
                return true; // 搜到了！
            }
        }
        //回溯
        board[i][j] = word[k]; // 恢复现场
        return false; // 没搜到
    }
    //分割回文串
    public List<List<String>> partition(String s) {
        List<List<String>> ans = new ArrayList<>();
        List<String> path = new ArrayList<>();
        part_dfs(0, 0, s, path, ans);
        return ans;
    }
    // 考虑 i 后面的逗号怎么选
    // start 表示当前这段回文子串的开始位置
    private void part_dfs(int i, int start, String s, List<String> path, List<List<String>> ans) {
        if (i == s.length()) { // s 分割完毕
            ans.add(new ArrayList<>(path)); // 复制 path
            return;
        }

        // 不分割，不选 i 和 i+1 之间的逗号
        if (i < s.length() - 1) { // i=n-1 时只能分割
            // 考虑 i+1 后面的逗号怎么选
            part_dfs(i + 1, start, s, path, ans);
        }

        // 分割，选 i 和 i+1 之间的逗号（把 s[i] 作为子串的最后一个字符）
        if (isPalindrome(s, start, i)) {
            path.add(s.substring(start, i + 1));
            // 考虑 i+1 后面的逗号怎么选
            // start=i+1 表示下一个子串从 i+1 开始
            part_dfs(i + 1, i + 1, s, path, ans);
            path.remove(path.size() - 1); //
        }
    }

    private boolean isPalindrome(String s, int left, int right) {
        while (left < right) {
            if (s.charAt(left++) != s.charAt(right--)) {
                return false;
            }
        }
        return true;
    }


}
