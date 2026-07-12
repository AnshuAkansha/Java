package queue;

import com.sun.source.tree.Tree;
import lombok.Data;

@Data
public class Pair {
    TreeNode node;
    int index;

    Pair(TreeNode node, int index)
    {
        this.node = node;
        this.index = index;
    }

    public TreeNode getNode() {
        return node;
    }

    public void setNode(TreeNode node) {
        this.node = node;
    }

    public int getIndex() {
        return index;
    }

    public void setIndex(int index) {
        this.index = index;
    }
}
