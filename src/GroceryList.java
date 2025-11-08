import java.util.ArrayList;
//ArrayList is imported to make it easier to create and manage an array or "list"

public class GroceryList {
    private ArrayList<String> myList;

    //This creates the new list using ArrayList.
    public GroceryList() {
        myList = new ArrayList();
    }

    //This method add the item the user types in into the array
    public boolean addItem(String item) {
        return myList.add(item);
    }

    //This method removes the item the user inputs
    public boolean removeItem(String item) {
        return myList.remove(item);
    }

    //This method prints all the items in the list unless the list is empty
    public void viewList() {
        if (myList.isEmpty()) {
            System.out.println("You don't have any items in your grocery list");
        } else {
            //This tells the program what items from the array it is supposed to print
            for (int num = 0; num < myList.size(); num++) {
                String theList = (String)myList.get(num);
                System.out.println(theList);
                //If you want the items in the list numbered use this instead
                //System.out.println((num + 1) + ". " + theList);
            }
        }
    }

    //This method clears all items from the list, this is irreversible!
    public void deleteList() {
        myList.clear();
    }

    //This method checks to see if a given item is in the list
    public boolean repeatedItem(String item) {
        return myList.contains(item);
    }

}
