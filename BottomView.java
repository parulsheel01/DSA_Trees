package Trees;
import java.util.*;
import java.util.Queue;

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
class Pair {
    TreeNode node;
    int hd;

    Pair(TreeNode node, int hd) {
        this.node = node;
        this.hd = hd;
    }
}
public class BottomView {
    public ArrayList<Integer> bottomview(TreeNode root){
        ArrayList<Integer> ans = new ArrayList<>();
        if(root == null){
            return ans;
        }

        Map<Integer, Integer> map = new TreeMap<>();
        Queue<Pair> q = new LinkedList<>();

        q.add(new Pair(root, 0));

        while(!q.isEmpty()){
            Pair p = q.remove();
            TreeNode temp = p.node;
            int hd = p.hd;

            map.put(hd, temp.val);

            if(temp.left!=null){
               q.add(new Pair(temp.left, hd-1));
            }
            if(temp.right!=null){
                q.add(new Pair(temp.right, hd+1));
            }
        }
        for(Map.Entry<Integer,Integer> entry : map.entrySet()){
            ans.add(entry.getValue());
        }
        return ans;
    }
    public static void main(String[] args) {
    /*
        Sample Binary Tree:
                20
               /  \
             8     22
            / \      \
           5   3      25
              / \
             10 14

        Bottom view: 5, 10, 3, 14, 25
    */

    TreeNode root = new TreeNode(20);
    root.left = new TreeNode(8);
    root.right = new TreeNode(22);
    root.left.left = new TreeNode(5);
    root.left.right = new TreeNode(3);
    root.right.right = new TreeNode(25);
    root.left.right.left = new TreeNode(10);
    root.left.right.right = new TreeNode(14);

    BottomView obj = new BottomView();
    ArrayList<Integer> bottom = obj.bottomview(root);

    System.out.println("Bottom View of the Binary Tree:");
    for (int val : bottom) {
        System.out.print(val + " ");
    }
}

}
