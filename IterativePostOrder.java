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
public class IterativePostOrder {
    public List<Integer> postorder(TreeNode root){
        Stack<TreeNode> st1 = new Stack<TreeNode>();
        Stack<TreeNode> st2 = new Stack<TreeNode>();
        List<Integer> ans = new ArrayList<Integer>();

        if(root == null) return ans;

        st1.push(root);
        while(!st1.isEmpty()){
            root = st1.pop();
            st2.push(root);
            if(root.left !=null) st1.push(root.left);
            if(root.right != null) st1.push(root.right);
        }
        while(!st2.isEmpty()){
            ans.add(st2.pop().val);
        }
        return ans;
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
