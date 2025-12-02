/*
 * Write your program inside the main method to find the order
 * which the bus the student needs to take will arrive
 * according to the assignemnt description. 
 *
 * To compile:
 *        javac BusStop.java
 * 
 * DO NOT change the class name
 * DO NOT use System.exit()
 * DO NOT change add import statements
 * DO NOT add project statement
 * 
 */
public class BusStop {

    public static void main(String[] args) {
        int charln = args.length;
        char[] buslist = new char[charln-1];
        char target = args[charln-1].charAt(0);
        int count = 0;
        boolean found = false;

        for (int i =0; i < buslist.length; i++) {
            buslist[i] = args[i].charAt(0);
        }

        while (found != true) {
            if (buslist[count] == target) {
                found = true;
            } else {
                count ++;
                if (count == buslist.length) {
                    found = true;
                    count = -2;
                }
            }
        }

        System.out.println(count+1);

    }
}
