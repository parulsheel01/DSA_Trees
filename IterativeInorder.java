package Trees;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

class TreeNode{
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode() {}
    TreeNode(int val){
        this.val=val;
    }
    TreeNode(int val, TreeNode left, TreeNode right){
        this.val=val;
        this.left=left;
        this.right=right;
    }
}
public class IterativeInorder {
    public List<Integer> inorderTraverse(TreeNode root){
        List<Integer> inorder = new ArrayList<Integer>();
        Stack<TreeNode> st = new Stack<TreeNode>();
        TreeNode node = root;
        while(true){
            if(node != null){
                st.push(node);
                node = node.left;
            }
            else{
                if(st.isEmpty()){
                    break;
                }
                node = st.pop();
                inorder.add(node.val);
                node = node.right;
            }
        }
        return inorder;
    }
    public static void main(String[] args) {
        /*
                  1
                 / \
                2   3
               / \   \
              4   5   6
        */

        TreeNode root = new TreeNode(1,
                            new TreeNode(2,
                                new TreeNode(4),
                                new TreeNode(5)),
                            new TreeNode(3,
                                null,
                                new TreeNode(6)));

        IterativePreOrder obj = new IterativePreOrder();
        List<Integer> result = obj.preorder(root);
        
        System.out.println("Preorder Traversal: " + result);
    }
}
