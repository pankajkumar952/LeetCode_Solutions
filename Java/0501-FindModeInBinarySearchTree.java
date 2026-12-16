

class Solution {
    List<Integer> result = new ArrayList<>();
    int prev = 0;
    int count = 0;
    int maxCount = 0;
    boolean first = true;

    public int[] findMode(TreeNode root) {
        inorder(root);

        int[] ans = new int[result.size()];

        for (int i = 0; i < result.size(); i++) {
            ans[i] = result.get(i);
        }

        return ans;
    }

    private void inorder(TreeNode root) {
        if (root == null) {
            return;
        }

        inorder(root.left);

        if (first || root.val != prev) {
            count = 1;
            first = false;
        } else {
            count++;
        }

        if (count > maxCount) {
            maxCount = count;
            result.clear();
            result.add(root.val);
        } else if (count == maxCount) {
            result.add(root.val);
        }

        prev = root.val;

        inorder(root.right);
    }
}
