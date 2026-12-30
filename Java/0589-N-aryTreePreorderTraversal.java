class Solution {
    public List<Integer> preorder(Node root) {
        List<Integer> result = new ArrayList<>();

        if (root == null) {
            return result;
        }

        result.add(root.val);

        for (Node child : root.children) {
            result.addAll(preorder(child));
        }

        return result;
    }
}
