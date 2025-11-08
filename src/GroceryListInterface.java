import java.util.Scanner;

public class GroceryListInterface {
    public static void main(String[]args) {

        //Calling on the constructor class and scanner class to access their methods
        GroceryList groceryList = new GroceryList();
        Scanner scanner = new Scanner(System.in);
        boolean editing = true;

        System.out.println("\n~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println("Please input one of the given numbers for the action you would like to perform:");

        //The editing boolean gives the user the option to terminate the program by breaking the loop
        while (editing) {
            System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
            System.out.println("\t1. View list");
            System.out.println("\t2. Add item to list");
            System.out.println("\t3. Remove item from list");
            System.out.println("\t4. Delete list");
            System.out.println("\t5. Exit application");
            //The scanner looks for a number corresponding to one of the options
            //If the user inputs something that is not an int or is not one of the ints listed this will ask them to try again
            int choice = 0;
            try
            {   choice = scanner.nextInt();}
            catch (Exception ex) {
                System.out.println("That was not one of the options! Please try again\n");
            }

            scanner.nextLine();

            switch (choice) {
                case 1:
                    //Case 1 calls for the list to be printed and waits for the user to say they are finished
                    System.out.println("Your grocery list:");
                    System.out.println("---------------------");
                    groceryList.viewList();
                    System.out.println("---------------------");
                    System.out.println("When finished viewing list type \"Done\"");
                    String closeList = scanner.nextLine();
                    while (!closeList.equalsIgnoreCase("Done")) {
                        System.out.println("If you don't type \"Done\" I'll just keep waiting");
                        closeList = scanner.nextLine();
                    }
                    break;
                case 2:
                    //Case 2 asks for a string, checks if the item already on the list, and adds the item if it is not
                    System.out.println("Please enter the name of your item:");
                    String addingItem = scanner.nextLine();
                    if (groceryList.repeatedItem(addingItem)) {
                        System.out.println("This item is already on the list\n");
                    } else {
                        groceryList.addItem(addingItem);
                        System.out.println("Item added\n");
                    }
                    break;
                case 3:
                    //Case 3 asks for the name of a string and removes it from the list if it is there
                    System.out.println("Please enter the name of the item you would like to remove:");
                    String removingItem = scanner.nextLine();
                    if (groceryList.removeItem(removingItem)) {
                        System.out.println("Item removed\n");
                    } else {
                        System.out.println("Item not found in list\n");
                        continue;
                    }
                    break;
                case 4:
                    //Case 4 deletes the whole list
                    System.out.println("List deleted\n");
                    groceryList.deleteList();
                    break;
                case 5:
                    //Case 5 terminates the program by breaking the loop
                    editing = false;
                    System.out.println("Exiting application");
                    break;
                default:
                    break;
            }
        }
    }
}
