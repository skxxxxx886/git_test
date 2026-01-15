package com.skx;

import com.sun.source.tree.Tree;

import java.util.*;

public class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    public TreeNode(){};

    public TreeNode(int val){
        this.val = val;
    }

    public TreeNode(TreeNode left, int val, TreeNode right) {
        this.left = left;
        this.val = val;
        this.right = right;
    }

    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<Integer>();
        preorder(root, result);
        return result;
    }

    //前序遍历
    public void preorder(TreeNode root, List<Integer> result) {
        if(root == null){
            return;
        }
        result.add(root.val);
        preorder(root.left,result);
        preorder(root.right,result);
    }

    //中序遍历
    public void inorder(TreeNode root, List<Integer> result) {
        if(root == null){
            return;
        }

        inorder(root.left,result);
        result.add(root.val);
        inorder(root.right,result);
    }
    //后序遍历
    public void postorder(TreeNode root, List<Integer> result) {
        if(root == null){
            return;
        }

        postorder(root.left,result);
        postorder(root.right,result);
        result.add(root.val);
    }

    //最大深度
    public int ans;
    public int maxDepth(TreeNode root) {
        if(root == null){
            return 0;
        }
        int lDepth = maxDepth(root.left);
        int rDepth = maxDepth(root.right);
        return Math.max(lDepth,rDepth) +1;
    }

    public int maxDepth2(TreeNode root) {
        int depth = 0;
        dfs(root, depth);
        return ans;
    }

    public void dfs(TreeNode root,int depth){
        if(root == null){
            return;
        }
        depth++;
        ans = Math.max(ans, depth);
        dfs(root.left,depth);
        dfs(root.right,depth);

    }

    //翻转二叉树
    public TreeNode invertTree(TreeNode root) {
        if(root == null){
            return null;
        }
        // 先递归翻转左右子树
        TreeNode leftNode = invertTree(root.left);
        TreeNode rightNode = invertTree(root.right);

        // 再交换左右子树
        root.left = rightNode;
        root.right = leftNode;
        return root;
    }

    //对称二叉树
    public boolean isSymmetric(TreeNode root) {
        return isMirror(root.left,root.right);
    }

    private boolean isMirror(TreeNode left, TreeNode right) {
        if(left == null && right == null){
            return true;
        }
        if (left == null || right == null) return false;

        if(left.val == right.val && isMirror(left.left,right.right) && isMirror(left.right,right.left))
        {
            return true;
        }
        return false;
    }

    //二叉树的直径
//    public int diameterOfBinaryTree(TreeNode root) {
//
//    }

    //二叉树的层序遍历
    public List<List<Integer>> levelOrder(TreeNode root) {
        if(root == null){
            return List.of();
        }
        List<List<Integer>> ans = new ArrayList<>();
        List<TreeNode> cur = new ArrayList<>();
        cur.add(root);
//        List<TreeNode> cur = List.of(root);等价
        while(!cur.isEmpty()){
            List<TreeNode> nxt = new ArrayList<>();
            List<Integer> vals = new ArrayList<>(cur.size());
//            List<Integer> vals = new ArrayList<>();

            for(TreeNode node : cur){
                vals.add(node.val);
                if(node.left!=null){
                    nxt.add(node.left);
                }
                if (node.right!=null){
                    nxt.add(node.right);
                }
            }
            cur = nxt;
            ans.add(vals);
        }
        return ans;
    }
    //验证二叉搜索树
    private long pre = Long.MIN_VALUE;
    public boolean isValidBST(TreeNode root) {
        if(root ==null){
            return true;
        }
        if(!isValidBST(root.left)){
            return false;
        }
        if(root.val <= pre){
            return false;
        }
        pre = root.val;
        if(isValidBST(root.right)){
            return true;
        }
        return false;
//        return isValidBST(root.right);
    }

    //二叉树的右视图
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> ans = new ArrayList<>();
        int depth = 0;
        dfs(root,depth,ans);
        return ans;
    }
    // 深度优先搜索：先右后左
    private void dfs(TreeNode root,int depth,List ans){
        if(root==null){
            return;
        }
        // 如果“当前深度”还没有元素，说明这是这一层看到的第一个节点
        if(depth == ans.size()){
            // 把这一层的“最右边节点”记录下来
            ans.add(root.val);
        }
        // 先往右走，再往左走
        dfs(root.right,depth+1,ans);
        dfs(root.left,depth+1,ans);
    }

    //二叉树的最近公共祖先
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(root==p||root==q||root==null){
            return root;// 找到 p 或 q 就不往下递归了
        }
        TreeNode left = lowestCommonAncestor(root.left,p,q);
        TreeNode right = lowestCommonAncestor(root.right,p,q);
        if(left != null && right != null){
            return root;
        }
        if(left != null){
            return left;
        } else if (right != null) {
            return right;
        }
        else {
            return null;
        }

    }
    //有序数组转为二叉搜索树
    public TreeNode sortedArrayToBST(int[] nums) {
        return dfs(nums,0, nums.length);
    }
    private TreeNode dfs(int[] nums, int left, int right){
        if (left == right){
            return null;
        }
        int m = (left + right) >>> 1;
        TreeNode leftNode = dfs(nums,left,m);
        TreeNode rightNode = dfs(nums,m+1,right);
        return new TreeNode(leftNode,nums[m],rightNode);
    }


    //二叉搜索树中第k小的元素 中序遍历就是在从小到大遍历节点值，所以遍历到的第 k 个节点值就是答案
    private int k;
    private int ans_;
    public int kthSmallest(TreeNode root, int k) {
        this.k = k;
        dfs(root);
        return ans;

    }
    private void dfs(TreeNode node){
        if(node ==null || k ==0 ){
            return;
        }

        dfs(node.left);
        if(--k == 0){
            ans = node.val;
        }
        dfs(node.right);
    }

    //二叉树展开为链表
    private TreeNode head;
    public void flatten(TreeNode root) {
        if(root == null){
            return;
        }
        flatten(root.right);
        flatten(root.left);
        root.left = null;
        root.right = head;
        head = root;
    }

    //从前序与中序遍历序列构造二叉树
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        int n = preorder.length;
        if (n == 0){
            return null;
        }
        int leftSize = indexOf(inorder, preorder[0]); // 左子树的大小
        int[] pre1 = Arrays.copyOfRange(preorder, 1, 1 + leftSize);
        int[] pre2 = Arrays.copyOfRange(preorder, 1 + leftSize, n);
        int[] in1 = Arrays.copyOfRange(inorder, 0, leftSize);
        int[] in2 = Arrays.copyOfRange(inorder, 1 + leftSize, n);
        TreeNode left = buildTree(pre1, in1);
        TreeNode right = buildTree(pre2, in2);
        return new TreeNode(left,preorder[0], right);

    }

    private int indexOf(int[] inorder, int x) {
        for (int i = 0;i< inorder.length ; i++){
            if(inorder[i] == x){
                return i;
            }
        }
        return -1;
    }

    //路径总和
    private int ans2;
    public int pathSum(TreeNode root, int targetSum) {
        Map<Long, Integer> cnt = new HashMap<>();
        //cnt存放 key某个前缀和的值 value这个前缀和在当前路径上出现了多少次
        cnt.put(0L,1);
        dfs(root,0,targetSum,cnt);
        return ans;
    }

    private void dfs(TreeNode node, long s, int targetSum, Map<Long, Integer> cnt) {
        if(node == null){
            return;
        }
        s += node.val;//从起点到现在为止的“路上所有节点值”加起来
        // 把 node 当作路径的终点，统计有多少个起点
        ans += cnt.getOrDefault(s - targetSum, 0);//走的过程中，一旦发现“有多少条路径的和刚好等于 targetSum”，就往 ans 里加。

        cnt.merge(s, 1, Integer::sum); // cnt[s]++
        dfs(node.left, s, targetSum, cnt);
        dfs(node.right, s, targetSum, cnt);
        cnt.merge(s, -1, Integer::sum); // cnt[s]-- 恢复现场（撤销 cnt[s]++）
    }

}
