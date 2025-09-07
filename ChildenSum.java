package Trees;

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
public class ChildenSum {
    public void changetree(TreeNode root){
        if(root == null){
            return;
        }
        int child = 0;
        if(root.left!=null){
            child = child + root.left.val;
        }
        if(root.right!=null){
            child = child + root.right.val;
        }
        if(child >= root.val){
            root.val = child;
        }
        else{
            if(root.left != null){
                root.left.val = root.val;
            }
            if(root.right != null){
                root.right.val = root.val;
            }
        }
        changetree(root.left);
        changetree(root.right);

        int total = 0;
        if(root.left != null) total = total + root.left.val;
        if(root.right != null) total = total + root.right.val;
        if(root.left != null || root.right != null) root.val = total;
    }
}
