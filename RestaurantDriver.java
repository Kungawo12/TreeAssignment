public class RestaurantDriver {
    public static void main(String[] args) {
    //Creating MenuItems 
        MenuItem[] items ={
            new MenuItem("Burger", 7.99, 3),
            new MenuItem("Pizza", 15.99, 1),
            new MenuItem("Tacos", 7.99, 2),
            new MenuItem("Fries", 3.49, 1),
            new MenuItem("Salad", 5.99, 2),
            new MenuItem("Soup", 4.99, 1),
            new MenuItem("Pasta", 10.99, 2),
            new MenuItem("Coffee", 2.49, 2),
            new MenuItem("Tea", 1.99, 2),
            new MenuItem("Cake", 10.99, 1),
            new MenuItem("Brownie", 2.99, 2),
            new MenuItem("Steak", 17.99, 1),
            new MenuItem("Fish", 19.99, 2),
            new MenuItem("Chicken", 15.99, 1),
            new MenuItem("Soda", 1.99, 4),
        };
        
    //Create two order
        Order order1 = new Order("N1");
        Order order2 = new Order("M1");

    //order sequence
        int[] order1Seq = {0, 3, 6, 9, 12, 2, 5, 8, 11, 14, 1, 4, 7, 10, 13};
        int[] order2Seq = {14, 11, 7, 3, 0, 1, 2, 5, 6, 8, 9, 10, 4, 12, 13};
            // Insert items into order1
            for (int index : order1Seq) {
                order1.insert(items[index]);
            }

            // Insert items into order2
            for (int index : order2Seq) {
                order2.insert(items[index]);
            }
    // testing each method
    System.out.println("============= Order 1===========");
    System.out.println("Preorder Traverse:");
    order1.preorder();
    System.out.println("Inorder Traverse:");
    order1.inorder();
    System.out.println("Postorder Traverse:");
    order1.postorder();
    System.out.println("Size: "+ order1.size());
    System.out.println("Depth: "+ order1.depth());
    System.out.println("TotalQty: "+ order1.getTotalQty());
    System.out.println("Search for Pasta: " + order1.search("Pasta"));
    System.out.println(order1);
    System.out.println("============= Order 2===========");
    System.out.println("Preorder Traverse:");
    order2.preorder();
    System.out.println("Inorder Traverse:");
    order2.inorder();
    System.out.println("Postorder Traverse:");
    order2.postorder();
    System.out.println("Size: "+ order2.size());
    System.out.println("Depth: "+ order2.depth());
    System.out.println("TotalQty: "+ order2.getTotalQty());
    System.out.println("Search for Pasta: " + order2.search("Pasta"));
    System.out.println(order2);

        }
}
