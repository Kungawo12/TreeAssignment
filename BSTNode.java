/**
 * The BSTNode class represents a single node in a binary search tree (BST),
 * holding a MenuItem object and references to its left and right children.
 * Each node stores:
 * - A MenuItem object as its data
 * - A left child (subtree)
 * - A right child (subtree)
 * @author Tenzin Kunga
 */
public class BSTNode{
    private MenuItem data;
    private BSTNode left;
    private BSTNode right;

    /**
     * Constructs a BSTNode with the specified MenuItem and child nodes.
     * @param data  the MenuItem stored in this node
     * @param left  the left child of this node
     * @param right the right child of this node
     */
    public BSTNode(MenuItem data, BSTNode left, BSTNode right){
        this.data = data;
        this.left = left;
        this.right = right;
    }
    
    /**
     * Gets the MenuItem stored in this node.
     * @return the MenuItem data
     */
    public MenuItem getData(){
        return this.data;
    }

    /**
     * Sets the MenuItem data for this node.
     * @param data the new MenuItem
     */
    public void setData(MenuItem data){
        this.data = data;
    }

    /**
     * Gets the left child of this node.
     * @return the left child node
     */
    public BSTNode getLeft(){
        return this.left;
    }

    /**
     * Sets the left child of this node.
     * @param left the node to be set as left child
     */
    public void setLeft(BSTNode left){
        this.left = left;
    }

    /**
     * Gets the right child of this node.
     * @return the right child node
     */
    public BSTNode getRight(){
        return this.right;
    }

    /**
     * Sets the right child of this node.
     * @param right the node to be set as right child
     */
    public void setRight(BSTNode right){
        this.right = right;
    }
}
