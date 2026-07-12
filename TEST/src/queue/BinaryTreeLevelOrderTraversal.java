package queue;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class BinaryTreeLevelOrderTraversal {

    public List<List<Integer>> levelOrder(TreeNode root)
    {
        List<List<Integer>> result = new ArrayList<>();
        Queue<Pair> queue = new LinkedList<>();
        queue.offer(new Pair(root, 0));
        queue.offer(null);
        int currentIndex = 0;
        List<Integer> level = new ArrayList<>();
        while(!queue.isEmpty())
        {
           Pair pair = queue.poll() ;
           TreeNode currentNode = pair.getNode();
           int index = pair.getIndex();
           if(index!=currentIndex)
            {
                result.add(level);
                level = new ArrayList<>();
                currentIndex = index;
            }
           level.add(currentIndex);
           level.add(currentNode.val);
           if(currentNode.left!=null)
           {
               queue.offer(new Pair(currentNode.left, index+1));
           }
           if(currentNode.right!=null)
           {
               queue.offer(new Pair(currentNode.left, index+1));
           }
            result.add(level);
        }
        return result;
    }
    public static void main(String[] args)
    {

    }
}
