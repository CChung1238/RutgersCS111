

public class Driver {
    /**
     * Navigate to the RURacing directory and compile the files using the following:
     * Compilation: javac -d bin *.java
     * Execution: java -cp bin Driver
     */
    public static void main(String[] args) {
        // Compilation: javac -d bin src/ruracing/Driver.java
        // Execution: java -cp bin ruracing.Driver
        // use -ea option when running, helps verify test cases

        // You will be responsible for implementing the methods in RURacing.java
        // To test your implementation you must create your own test cases
        // and verify that your implementation is correct. All methods will be
        // tested through RURacing.methodName() calls.

        // 1. 트랙 파일 이름 설정
        String filename = "track0.in"; // 트랙 정보가 담긴 파일 이름

        // 2. readTrackFile 메소드를 사용해 파일에서 좌표 읽기
        int[] points = RURacing.readTrackFile(filename);

        // 4. createRaceway를 사용해 맵 생성
        char[][] map = RURacing.createRaceway(points);

        // 5. printMap으로 맵 출력
        System.out.println("\nGenerated map:");
        RURacing.printMap(map);


        // 이동 전 맵 출력
        System.out.println("\nMap Before moving racer:");
        //RURacing.printMap(map);

        // Racer1 테스트
        // RURacing.racer1(map);

        // Racer2 test
        // RURacing.racer2(map);

        // Racer3 test
        RURacing.racer4(map);

        // 이동 후 맵 출력
        //System.out.println("\nMap after moving racer:");
        //RURacing.printMap(map);

    }

}
