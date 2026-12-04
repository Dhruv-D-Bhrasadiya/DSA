class Solution {
    int ans = 0;
    public int averageOfSubtree(TreeNode root) {
        solve(root);
        return ans;
    }
    private void solve(TreeNode root) {
        if (root == null) return;
        int count = getCount(root);
        int sum = getSum(root);

        if (sum / count == root.val) ans++;

        solve(root.left);
        solve(root.right);
    }
    private int getSum(TreeNode root){
        if (root == null) return 0;
        return root.val + getSum(root.right) + getSum(root.left);
    }
    private int getCount(TreeNode root){
        if (root == null) return 0;
        return 1 + getCount(root.right) + getCount(root.left);
    }
}