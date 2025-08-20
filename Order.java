/**
 * The Order class represents a restaurant order for a specific table.
 * It stores MenuItem objects in a binary search tree (BST) and provides
 * various methods to manipulate and retrieve order-related information.
 */
public class Order {
    private BSTNode root;
    private String tableID;
    private static String restaurantName = "Peace Café"; 

    /**
     * Constructs a new Order object for the given table.
     * @param tableID ID of the table associated with this order
     */
    public Order(String tableID){
        this.tableID = tableID;
        this.root = null;
    }
    
    // ---------- BST Insertion ----------
    
    /**
     * Recursively inserts a MenuItem into the BST.
     * If the item already exists (based on name), it updates the quantity.
     */
    private void insert(BSTNode current, MenuItem element){
        if(element.compareTo(current.getData())==0)
            current.getData().setQuantity(current.getData().getQuantity() + element.getQuantity());

        else if(element.compareTo(current.getData()) < 0)
            if(current.getLeft() != null)
                insert(current.getLeft(),element);
            else 
                current.setLeft(new BSTNode(element,null,null));
        else if(element.compareTo(current.getData()) > 0)
            if(current.getRight() != null)
                insert(current.getRight(),element);
            else
                current.setRight(new BSTNode(element, null, null));
    }

    /**
     * Public method to insert a MenuItem into the order.
     * @param element the MenuItem to insert
     */
    public void insert(MenuItem element){
        if(root == null)
            root = new BSTNode(element, null, null);
        else
            insert(root,element);
    }

    // inorder Traversals

    private void inorder(BSTNode root){
        if(root != null){
            if(root.getLeft() != null)
                inorder(root.getLeft());
            System.out.println(root.getData()+"\t");
            if(root.getRight() != null)
                inorder(root.getRight());
        }
    }
    public void inorder(){
        inorder(this.root);
        System.out.println();
    }

    // preorder Traversals

    public void preorder(BSTNode root){
        if(root != null){
            System.out.println(root.getData() +"\t");
            if(root.getLeft() != null)
                preorder(root.getLeft());
            if(root.getRight() != null)
                preorder(root.getRight());
        }
    }
    public void preorder(){
        preorder(this.root);
        System.out.println();
    }
    
    // postorder Traversals

    public void postorder(BSTNode root){
        if(root != null){
            if(root.getLeft() != null)
                postorder(root.getLeft());
            if(root.getRight() != null)
                postorder(root.getRight());
            System.out.println(root.getData()+"\t");
        }
    }
    public void postorder(){
        postorder(this.root);
        System.out.println();
    }
    
    /**
     * Returns the number of nodes (MenuItems) in the tree.
     */
    public static int treeSize(BSTNode root){
        if(root == null)
            return 0;
        return 1 + treeSize(root.getLeft()) + treeSize(root.getRight());
    }

    public int size(){
        return treeSize(this.root);
    }
    
    /**
     * Calculates the depth (height) of the BST.
     * @return the maximum depth of the tree
     */
    private int depth(BSTNode node){
        if(node == null)
            return -1;
        return 1+ Math.max(depth(node.getLeft()), depth(node.getRight()));
    }

    public int depth(){
        return depth(this.root);
    }

    /**
     * Calculates the total quantity of items in the order.
     */
    private int getTotalQty(BSTNode node){
        if(node == null)
            return 0;
        return node.getData().getQuantity() + getTotalQty(node.getLeft()) + getTotalQty(node.getRight());
    }

    public int getTotalQty(){
        return getTotalQty(this.root);
    }

    /**
     * Searches for a MenuItem by name in the BST.
     * @param name the name of the item to search for
     * @return the MenuItem if found; otherwise, null
     */
    private MenuItem search(BSTNode node, String name){
        if(node == null){
            return null;
        }
        if (node.getData().getName().equalsIgnoreCase(name)) {
            return node.getData();
        } else if (name.compareToIgnoreCase(node.getData().getName()) < 0) {
            return search(node.getLeft(), name);
        } else {
            return search(node.getRight(), name);
        }
    }

    public MenuItem search(String name){
        return search(this.root, name);
    }

    // =========Total and  cost Calculation=======
    private double getTotalBeforeTax(BSTNode node){
        if(node == null)
            return 0.0;
        double total = node.getData().getPrice() * node.getData().getQuantity();
        return total + getTotalBeforeTax(node.getLeft()) + getTotalBeforeTax(node.getRight());
    }

    public double getTotalBeforeTax(){
        return getTotalBeforeTax(this.root);
    }

    /**
     * Calculates the tip amount based on given percentage.
     * @param percent tip percentage (e.g., 15 for 15%)
     * @return calculated tip amount
     */
    public double getTip(double percent){
        return getTotalBeforeTax() * (percent / 100.0);
    }

    /**
     * Calculates the tax amount based on given percentage.
     * @param percent tax percentage (e.g., 8 for 8%)
     * @return calculated tax amount
     */
    public double getTax(double percent){
        return getTotalBeforeTax() * (percent / 100.0);
    }

    // ==========Receipt Generation=======
    private String inorderString(BSTNode node){
        if(node == null){
            return "";
        }

        String result = "";
        result += inorderString(node.getLeft());
        
        MenuItem item = node.getData();
        double total = item.getPrice() * item.getQuantity();
        result += item.getName() + "\t\t" + String.format("$%.2f", item.getPrice()) + "\t"
            + item.getQuantity() + "\t" + String.format("$%.2f", total) + "\n";

        result += inorderString(node.getRight());
        return result;
    }
    
    /**
     * Returns a nicely formatted string representation of the order.
     * Includes item list, subtotal, tax, tip, and grand total.
     */
    public String toString(){
        String output = "";
        
        output += restaurantName + "Table" + tableID + "\n";
        output += "------------------------------------------------------------\n";
        output += "Item\t\tPrice\tQty\tTotal\n";
        output += "------------------------------------------------------------\n";
        output += inorderString(this.root);
        
        double totalBeforeTax = getTotalBeforeTax();
        double tax = getTax(8.0);
        double tip = getTip(20.0);
        double totalAfterTaxAndTip = totalBeforeTax + tax + tip;

        output += "------------------------------------------------------------\n";
        output += "Total:\t\t\t\t" + String.format("$%.2f", totalBeforeTax ) + "\n";
        output += "Tax:\t\t\t\t" + String.format("$%.2f", tax) + "\n";
    output += "Tip:\t\t\t\t" + String.format("$%.2f", tip) + "\n";
    output += "------------------------------------------------------------\n";
    output += "Grand total:\t\t\t" + String.format("$%.2f", totalAfterTaxAndTip) + "\n";

    return output;
    }
}


