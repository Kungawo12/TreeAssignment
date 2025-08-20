
import java.text.DecimalFormat;

/**
 * The MenuItem class represents a single item on a restaurant's menu.
 * It includes information such as the item's name, price, and quantity ordered.
 * This class implements Comparable to allow ordering based on item name.
 */

public class MenuItem implements Comparable<MenuItem>{
    private String name;
    private double price;
    private int quantity;

    /**
     * Constructs a MenuItem with the given name, price, and quantity.
     *
     * @param name     the name of the item
     * @param price    the price of the item
     * @param quantity the quantity ordered
     */
    public MenuItem(String name, double price, int quantity){
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    /**
     * gets the name of the menu item
     * @return name of the item
     */
    public String getName(){
        return this.name;
    }

    /**
     * sets the name of the menu item
     * @param name of the item
     */
    public void setName(String name){
        this.name = name;
    }

    /**
     * Gets the unit price of the menu item. 
     * @return the unit price
     */
    public double getPrice(){
        return this.price;
    }

    /**
     * Sets the unit price of the menu item.
     * @param price the new price
     */
    public void setPrice(double price){
        this.price = price;
    }

    /**
     * Gets the quantity ordered of the menu item.
     * @return the quantity
     */
    public int getQuantity(){
        return this.quantity;
    }

    /**
     * Sets the quantity ordered of the menu item.
     * @param quantity the new quantity
     */
    public void setQuantity(int quantity){
        this.quantity = quantity;
    }

    /**
     * Returns a string representation of the menu item,
     * including the name, price, quantity, and total cost.
     * @return a formatted string for display
     */
    @Override
    public String toString(){
        String output = "";
        double total = price *quantity ;
        DecimalFormat df = new DecimalFormat("$0.00");
        output += this.name + "\t";
        output += df.format(this.price)+ "\t";
        output += this.quantity + "\t";
        output +=  df.format(total);

        return output;
    }

    /**
     * Compares this menu item to another for equality based on name (case-insensitive).
     * @param obj the object to compare with
     * @return true if the names match (case-insensitive), false otherwise
     */
    @Override
    public boolean equals(Object obj){
        boolean output = false;
        if(obj == null || !(obj instanceof MenuItem))
            return false;

        MenuItem otherMenuItem = (MenuItem) obj;
        if(this.name.equalsIgnoreCase(otherMenuItem.name))
            output= true;
        
        return output;
    }
    
    /**
     * Compares this item with another item based on name alphabetically (case-insensitive).
     * @param other the other MenuItem to compare
     * @return a negative integer, zero, or a positive integer as this name is less than,
     *  equal to, or greater than the specified name
     */
    @Override
    public int compareTo(MenuItem other){
        int output = 0;
        if (this.name.compareToIgnoreCase(other.name)>0)
            output = 1;
        else if(this.name.compareToIgnoreCase(other.name)< 0)
            output = -1;
        
        return output;
    }

}

