
/*************************************************************************
 *  Compilation:  javac FloorIsLava.java
 *  Execution:    java FloorIsLava n
 *
 *  @author Shane Haughton, Maaz Mansuri
 *
 **************************************************************************/

public class FloorIsLava {

    public static void main (String[] args) {
        int n = Integer.parseInt(args[0]);
        
        if (n<0) {
            System.out.println("error");
        } else {
            for (int i = 1; i <= n; i++) {
                if (i %2 == 0) {
                    System.out.print(i + " ");
                }
            }

            while (n > 0) {
                if (n%2 == 1) {
                    System.out.print(n + " ");
                }
                n--;
            }
        }
    }
}
