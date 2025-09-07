package Trees;

import java.util.ArrayList;
import java.util.Currency;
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
public class BoundaryTraversal {
    public void leafboundary(TreeNode root, ArrayList<Integer> res){
        TreeNode node = root.left;
        while(node!=null){
            if(isLeaf(node)==false){
                res.add(node.val);
            }
            if(node.left!=null){
                node = node.left;
            }
            else{
                node = node.right;
            }
        }
    }
    public void rightboundary(TreeNode root, ArrayList<Integer> res){
        ArrayList<Integer> temp = new ArrayList<Integer>();
        TreeNode node = root.right;
        while(node!=null){
            if(isLeaf(node)==false){
                temp.add(node.val);
            }
            if(node.right!=null){
                node = node.right;
            }
            else{
                node = node.left;
            }
        }
        for(int i=temp.size()-1;i>=0;i--){
            res.add(temp.get(i));
        }
    }
    public void leafnode(TreeNode root, ArrayList<Integer> res){
        TreeNode node = root;
        if(isLeaf(root)){
            res.add(root.val);
            return;
        }
        if(root.left!=null){
            leafnode(root.left,res);
        }
        if(root.right!=null){
            leafnode(root.right, res);
        }
    }
    public boolean  isLeaf(TreeNode node){
        if(node.left == null && node.right == null){
            return true;
        }
        else{
            return false;
        }
    }
    public ArrayList<Integer> printBoundary(TreeNode root){
        ArrayList<Integer> ans = new ArrayList<>();
        if(isLeaf(root) == false){
            ans.add(root.val);
        }
        leafboundary(root, ans);
        leafnode(root, ans);
        rightboundary(root, ans);
        return ans;
    }
}
