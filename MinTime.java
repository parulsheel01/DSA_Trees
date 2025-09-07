package Trees;
//minimum time to burn BT from a node 
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

public class TreeNode<T> {
    public T data;
    public TreeNode<T> left;
    public TreeNode<T> right;

    public TreeNode(T data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }

    public TreeNode(T data, TreeNode<T> left, TreeNode<T> right) {
        this.data = data;
        this.left = left;
        this.right = right;
    }
}
public class MinTime {
    public static int findMaxDistance(HashMap<TreeNode<Integer>, TreeNode<Integer>> mpp, TreeNode<Integer> target){
        Queue<TreeNode<Integer>> q = new LinkedList<>();
        q.offer(target);
        HashMap<TreeNode<Integer>,Integer> vis = new HashMap<>();
        vis.put(target,1);
        int maxi = 0;
        while(!q.isEmpty()){
            int size = q.size();
            int fl = 0;
            for(int i=0;i<size;i++){
                TreeNode<Integer> node = q.poll();
                if(node.left != null && vis.get(node.left) == null){
                    fl = 1;
                    vis.put(node.left, 1);
                    q.offer(node.left);
                }
                if(node.right != null && vis.get(node.right) == null){
                    fl = 1;
                    vis.put(node.right, 1);
                    q.offer(node.right);
                }
                if(mpp.get(node) != null && vis.get(mpp.get(node)) == null){
                    fl = 1;
                    vis.put(mpp.get(node), 1);
                    q.offer(mpp.get(node));
                }
            }
            if(fl == 1) maxi ++;
        }
        return maxi;
    }
    public static TreeNode<Integer> bfsToMapParents(TreeNode<Integer> root, HashMap<TreeNode<Integer>, TreeNode<Integer>> mpp, int start){
        Queue<TreeNode<Integer>> q = new LinkedList<>();
        q.offer(root);
        TreeNode<Integer> res = new TreeNode<>(-1);
        while(!q.isEmpty()){
            TreeNode<Integer> node = q.poll();
            if(node.data == start){
                res = node;
            }
            if(node.left != null){
                q.offer(node.left);
                mpp.put(node.left, node);
            }
            if(node.right != null){
                q.offer(node.right);
                mpp.put(node.right, node);
            }
        }
        return res;
    }
    public static int timetoburn(TreeNode<Integer> root, int start){
        HashMap<TreeNode<Integer>, TreeNode<Integer>> mpp = new HashMap<>();
        TreeNode<Integer> target = bfsToMapParents(root, mpp, start);
        int maxi = findMaxDistance(mpp, target);
        return maxi;
    }
}
