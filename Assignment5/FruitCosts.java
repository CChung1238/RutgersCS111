/**
 * FruitCosts 
 * 
 * 1. This program reads in a list of fruits and their costs from a file (args[0]).
 * 2. Then finds the two lowest cost fruits and prints their names and costs
 * along with the total cost.
 * 
 * @author Srimathi Vadivel
 * @author Sarah Benedicto
 */
public class FruitCosts {
    /**
     * Main function to execute the program
     * 
     * @param args command-line arguments, where args[0] is the file name to read from
     */
    public static void main(String[] args) {

	// Do not remove this line, it opens the file for reading.
	StdIn.setFile(args[0]);

	// StdIn.readDouble, StdIn.readString() to read from the file
	
	// WRITE YOUR CODE HERE
    int num_of_fruits;
    num_of_fruits = StdIn.readInt();
    String[] fruit_names = new String[num_of_fruits];
    double[] fruit_costs = new double[num_of_fruits];


    for (int i =0 ; i< num_of_fruits; i++) 
    {
        fruit_names[i]  = StdIn.readString();
        fruit_costs[i] = StdIn.readDouble();
    }

    double lowest = fruit_costs[0];
    double secondlowest =  fruit_costs[0];
    int lowestIndex = 0;
    int secondlowestIndex = 0;
    double total;

    for (int j =0 ; j< num_of_fruits; j++) {
        if (fruit_costs[j] < lowest) {
            lowest = fruit_costs[j];
            lowestIndex = j;
        }     
    }

    for (int j =0 ; j< num_of_fruits; j++) {

        if (fruit_costs[j] < secondlowest) {
            if (fruit_costs[j] != lowest) {
                secondlowest = fruit_costs[j];
                secondlowestIndex = j;
            }
            
        }     
    }

    System.out.println(fruit_names[lowestIndex] + " " + fruit_costs[lowestIndex]);
    System.out.println(fruit_names[secondlowestIndex] + " " + fruit_costs[secondlowestIndex]);

    total = fruit_costs[lowestIndex] + fruit_costs[secondlowestIndex];
    
    System.out.printf("Total %.2f%n", total);
}
}
