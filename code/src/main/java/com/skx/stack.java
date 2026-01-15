package com.skx;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

public class stack {
    //有效的括号
    public boolean isValid(String s) {
        if(s.length() % 2 != 0){
            return false;
        }
        Map<Character, Character> mp = new HashMap<>(){{
            put(')', '(');
            put(']', '[');
            put('}', '{');
        }};
        Deque<Character> st = new ArrayDeque<>();
        for(char c : s.toCharArray()){
            if( !mp.containsKey(c)){
                st.push(c);
            } else if (st.isEmpty() || st.pop() != mp.get(c)) {
                return false;
            }
        }
        return st.isEmpty();
    }
    //字符串解码
    public String decodeString(String s) {
        return decode(s.toCharArray());

    }
    private int i =0;

    private String decode(char[] s) {
        StringBuilder res = new StringBuilder();
        int k = 0;
        while(i<s.length){
            char c = s[i];
            i++;
            if(Character.isLetter(c)){//如果c是字母
                res.append(c);
            } else if (Character.isDigit(c)) {
                k = k * 10 + (c-'0');
            } else if (c == '[') {
                String t = decode(s);
//                res.repeat(t,k);
                for (int j = 0; j < k; j++) {
                    res.append(t);
                }
                k = 0;
            }else {
                break;
            }
        }
        return res.toString();
    }
    //每日温度
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] ans = new int[n];
        Deque<Integer> st = new ArrayDeque<>();
        for(int i = n-1; i>= 0 ; i--){
            int t = temperatures[i];;
            while(!st.isEmpty() && t >= temperatures[st.peek()]){
                st.pop();//最后留下的栈顶，永远满足：temperatures[st.peek()] > t
            }
            if(!st.isEmpty()){
                ans[i] = st.peek() - i;
            }
            st.push(i);
        }
        return ans;
    }


}
//最小栈
class MinStack {
    private final Deque<int[]> st = new ArrayDeque<>();
    public MinStack() {
        // 添加栈底哨兵 Integer.MAX_VALUE
        // 这里的 0 写成任意数都可以，反正用不到
        st.push(new int[]{0, Integer.MAX_VALUE});
    }

    public void push(int val) {
        st.push(new int[]{val, Math.min(getMin(),val)});
    }

    public void pop() {
        st.pop();
    }

    public int top() {
        return st.peek()[0];
    }

    public int getMin() {
        return st.peek()[1];
    }
}
