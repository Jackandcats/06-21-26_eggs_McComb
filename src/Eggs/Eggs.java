package Eggs;
//Importing scanner for use later
import java.util.Scanner;

public class Eggs
{
    public static void main()
    {

        //Initializing Scanner variable so we can get user input later
        Scanner input = new Scanner(System.in);

        //Initializing variables to store user input
        int inputEggs;

        //initializing variables to store information to present in receipt
        int dozenEggs;
        int looseEggs;
        double dozenEggsCostOwed;
        double looseEggsCostOwed;
        double finalCostOwed;

        //initializing variables that store the cost of each type of egg
        double dozenEggsCost = 3.25; //Cost per dozen
        double looseEggsCost = 0.45; //Cost per egg

       //Prints an introduction to terminal
        System.out.println("Howdy Pardner! \n" + "Welcome to Meadowdale Dairy Farms, seller of the finest eggs in this here country!");

        System.out.println();//Makes a space in terminal for easier readability

        //Takes the user's input and stores it in inputEggs
        System.out.print("Now then, how many eggs would ya like to order? ");
        inputEggs = input.nextInt();

        System.out.println();//Makes a space in terminal for easier readability

        System.out.println("Yeeeeehaw! Let me just print yer receipt and you can be on your way!");

        System.out.println();//Makes a space in terminal for easier readability

        //Calculates amount of dozens and loose eggs through division and mod operator
        dozenEggs = inputEggs / 12;
        looseEggs = inputEggs % 12;

        //calculates final cost of dozen eggs and loose eggs and stores them in variable to be presented to user later
        dozenEggsCostOwed = dozenEggs * dozenEggsCost;
        looseEggsCostOwed = looseEggs * looseEggsCost;

        //Combines all cost owed to present to user later
        finalCostOwed = dozenEggsCostOwed + looseEggsCostOwed;

        System.out.println("-------------------------------------");//line for receipt visual

        System.out.println();//Makes a space in terminal for easier readability

        //Concatenates inputEggs with a string to tell user how many eggs they ordered
        System.out.println("You ordered " + inputEggs + " eggs.");

        System.out.println();//Makes a space in terminal for easier readability

        //Concatenates dozensEggs & dozenEggsCostOwed with a string to tell user how many dozens of eggs they will receive as well as the cost for them
        //Formats dozenEggsCostOwed so it always has two decimal places
        System.out.println("That's " + dozenEggs + " dozen at $3.25 each for a total of $" + String.format("%.2f", dozenEggsCostOwed) + ".");

        System.out.println();//Makes a space in terminal for easier readability

        //Concatenates looseEggs & looseEggsCostOwed with a string to tell user how many loose of eggs they will receive as well as the cost for them
        //Formats looseEggsCostOwed so it always has two decimal places
        System.out.println("And " + looseEggs + " loose eggs at $0.45 each for a total of $" + String.format("%.2f", looseEggsCostOwed) + ".");

        System.out.println();//Makes a space in terminal for easier readability

        System.out.println("-------------------------------------");//line for receipt visual

        System.out.println();//Makes a space in terminal for easier readability

        //Concatenates finalCostOwed with a string to tell user their final cost
        //Formats finalCostOwed so it always has two decimal places
        System.out.println("Your total amount owed is $" + String.format("%.2f", finalCostOwed) + ".");

    }
}
