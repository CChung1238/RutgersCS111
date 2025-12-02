
/*************************************************************************
 *  Compilation:  javac Elevator.java
 *  Execution:    java Elevator 'number of floors' 'floor requests' 'number of restricted floors' 'optional passcode'
 *
 *  @author Pooja Kedia
 *  @author Vidushi Jindal
 *
 *************************************************************************/
public class Elevator {
    
    public static void main ( String[] args ) {
        int totalFloor = Integer.parseInt(args[0]);
        int floorReq = Integer.parseInt((args[1]));
        int restrictedFloor = Integer.parseInt((args[2]));

        // initailize the variables
        int[] elevator = {1,1};
        int[] goal = new int[10];
        int[] distance = {0,0};

        boolean runnable = true;
        
        int i = 0;

        // store the requested floors
        while (floorReq > 0 ) {
            goal[i] = floorReq % 10;
            floorReq /= 10;
            i ++;
        }

        // check if runnable
        for (int j = 0; j < i; j++) {
            if (goal[j] > totalFloor) {
                runnable = false;
                break;
            }
        }

        // run simulation
        if (runnable == false) {
            System.out.println("Error");
        } else {
            i = 0;
            while (i < goal.length && goal[i] != 0) {

                distance[0] = goal[i] - elevator[0];
                distance[1] = goal[i] - elevator[1];

                if (distance[0] < 0) {
                    distance[0] *= -1;
                }
                if (distance[1] < 0) {
                    distance[1] *= -1;
                }

                if (distance[0] <= distance[1]) {
                    elevator[0] = goal[i];
                    System.out.println("1 " + elevator[0]);
                } else {
                    elevator[1] = goal[i];
                    System.out.println("2 " + elevator[1]);
                }

                if (totalFloor - restrictedFloor < goal[i]) {
                    int passcode = Integer.parseInt((args[3]));
                    if (passcode % totalFloor == goal[i] || (passcode % totalFloor == 0 && goal[i] == totalFloor)) {
                        System.out.println("Granted");
                    } else {
                        System.out.println("Denied");
                    }
                }

                i++;
            }

        }
     }
}
