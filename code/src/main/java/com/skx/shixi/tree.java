package com.skx.shixi;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class tree {
    //中序遍历
    public List<Integer> inorderTraversal(TreeNode root){
        List<Integer> result = new ArrayList<>();
        inorder(root,result);
        return result;
    }

    private void inorder(TreeNode root, List<Integer> result) {
        if(root == null){
            return;
        }
        inorder(root.left,result);
        result.add(root.val);
        inorder(root.right,result);
    }

    private void preorder(TreeNode root, List<Integer> result) {
        if(root == null){
            return;
        }
        result.add(root.val);
        preorder(root.left,result);
        preorder(root.right,result);
    }

    private void aforder(TreeNode root, List<Integer> result) {
        if(root == null){
            return;
        }
        aforder(root.left,result);
        aforder(root.right,result);
        result.add(root.val);
    }

    //二叉树的最大深度
    public int maxDepth(TreeNode root){
        if(root==null){
            return 0;
        }
        int lDepth = maxDepth(root.left);
        int rDepth = maxDepth(root.right);
        return (Math.max(lDepth,rDepth)+1);
    }
    //翻转二叉树
    public TreeNode invertTree(TreeNode root){
        if(root==null){
            return null;
        }
        TreeNode leftNode = invertTree(root.left);
        TreeNode rightNode = invertTree(root.right);
        root.left = rightNode;
        root.right = leftNode;
        return root;
    }
    //对称二叉树
    public boolean isSymmetric(TreeNode root){
        return isMirror(root.left,root.right);
    }

    private boolean isMirror(TreeNode left, TreeNode right) {
        if(left==null && right == null){
            return true;
        }
        if(left==null || right == null){
            return false;
        }
        if(left.val== right.val&& isMirror(left.left,right.right)&&isMirror(left.right,right.left)){
            return true;
        }
        return false;
    }
    //二叉树的直径

    //二叉树的层序遍历
    private List<List<Integer>> ans = new ArrayList<>();
    public List<List<Integer>> levelOrder(TreeNode root){
        if(root==null){
            return List.of();
        }
        List<TreeNode> cur = new ArrayList<>();
        cur.add(root);
        while(!cur.isEmpty()){
            List<Integer> val = new ArrayList<>();
            List<TreeNode> nxt = new ArrayList<>();
            for(TreeNode node:cur){
                val.add(node.val);
                if(node.left!=null){
                    nxt.add(node.left);
                }
                if(node.right != null){
                    nxt.add(node.right);
                }
            }
            ans.add(val);
            cur = nxt;
        }
        return ans;
    }
    //有序数组转为二叉搜索树
    public TreeNode sortedArrayToBST(int[] nums){
        int left = 0;
        int right = nums.length;
        return dfs(nums,left,right);
    }

    private TreeNode dfs(int[] nums, int left, int right) {
        if(left==right){
            return null;
        }
        int m = (left+right) >>>1;
        TreeNode leftNode = dfs(nums,left,m);
        TreeNode rightNode = dfs(nums,m+1,right);

        return new TreeNode(nums[m],leftNode,rightNode);
    }
    //验证二叉搜索树
    private long pre = Long.MIN_VALUE;//注意是long
    public boolean isValidBST(TreeNode root) {
        if(root==null){
            return true;
        }
        if(!isValidBST(root.left)){
            return false;
        }
        if(root.val<=pre){
            return false;
        }
        pre = root.val;
        return isValidBST(root.right);
    }
    //二叉搜索树中第k小元素
    private int k;
    private int ansk;
    public int kthSmallest(TreeNode root, int k){
        this.k = k;
        order(root);
        return ansk;
    }

    private void order(TreeNode root) {
        if(root==null||k==0){
            return;
        }
        order(root.left);
        if(--k==0){
            ansk=root.val;
        }
        order(root.right);
    }
    //二叉树右视图
    public List<Integer> rightSideView(TreeNode root){
        int depth = 0;
        List<Integer> ans = new ArrayList<>();
        dfsr(root,depth,ans);
        return ans;
    }

    private void dfsr(TreeNode root, int depth, List<Integer> ans) {
        if(root==null){
            return;
        }
        if(depth ==ans.size()){
            ans.add(root.val);
        }
        dfsr(root.right,depth+1,ans);
        dfsr(root.left,depth+1,ans);
    }

    //二叉树展开为链表
    private TreeNode head;
    public void flatten(TreeNode root){
        if(root==null){
            return;
        }
        flatten(root.right);
        flatten(root.left);
        root.left=null;
        root.right = head;
        head = root;
    }
    //从前序和中序遍历序列构造二叉树
    public TreeNode buildTree(int[] preorder, int[] inorder){
        int n = preorder.length;
        if(n==0){
            return null;
        }
        int leftsize = indexof(inorder,preorder[0]);
        int[] pre1 = Arrays.copyOfRange(preorder,1,leftsize+1);
        int[] pre2 = Arrays.copyOfRange(preorder,leftsize+1,n);
        int[] in1 = Arrays.copyOfRange(inorder,0,leftsize);
        int[] in2 = Arrays.copyOfRange(inorder,leftsize+1,n);
        TreeNode left = buildTree(pre1,in1);
        TreeNode right = buildTree(pre2,in2);
        return new TreeNode(preorder[0],left,right);
    }

    private int indexof(int[] inorder, int x) {
        for(int i =0;;i++){
            if(inorder[i]==x){
                return i;
            }
        }
    }

    //最近公共祖先
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q){
        if (root == null || root == p || root == q) {
            return root;
        }
        TreeNode left= lowestCommonAncestor(root.left,p,q);
        TreeNode right = lowestCommonAncestor(root.right,p,q);
        if(left!=null && right!=null){
            return root;
        }
        if(left!=null && right==null){
            return left;
        }
        if(left==null && right!=null){
            return right;
        }
        return null;
    }

    //二叉树的直径
    private int ansd;
    public int diameterOfBinaryTree(TreeNode root) {
        dfsd(root);
        return ansd;
    }

    private int dfsd(TreeNode root) {
        if(root==null){
            return -1;
        }
        int lLen = dfsd(root.left)+1;
        int rLen = dfsd(root.right)+1;
        ansd = Math.max(lLen+rLen,ansd);
        return Math.max(lLen,rLen);
    }

}
