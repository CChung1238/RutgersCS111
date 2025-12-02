
/**
 * Compilation: javac EgyptianPyramid.java
 * Execution:   java EgyptianPyramid 'size of grid' 'number of initial blocks'
 * 
 * @author Ayla Muminovic
 * @author Kushi Sharma
 * 
 * DO NOT change the class name
 * DO NOT use System.exit()
 * DO NOT change add import statements
 * DO NOT add project statement
 */
public class EgyptianPyramid {
    
    public static void main(String[] args) {
        int size = Integer.parseInt((args[0]));
        int bricks = Integer.parseInt(args[1]);
        boolean done = false;
        char[][] pyramid = new char[size][size];


        //initialize the value of the array
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j ++) {
                pyramid[i][j] = '=';
            }
        }

        int rows = size-1;
        int cols = 0;
        int count = 0;

        int height = (size + 1) /2;
        
        while (done != true) {
            if (bricks <= 0) {
                done = true;
            } else {
                pyramid[rows][cols] = 'X';
                cols ++;
                bricks --;
                if (cols == size-count) {
                    rows --;
                    count ++;
                    cols = count;
                }
                if (count == height) {
                    done = true;
                }
            }
        }



        //print pyramid
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j ++) {
                System.out.print(pyramid[i][j]);
            }
            System.out.println();
        }

        System.out.println(bricks + " Bricks Remaining");


    }
}
