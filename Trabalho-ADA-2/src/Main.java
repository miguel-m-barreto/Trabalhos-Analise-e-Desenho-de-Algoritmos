import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    //String constant to print if the player is stuck
    private static final String STUCK = "Stuck";

    public static void main(String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));

        //read the number of rows, columns and test cases
        //first line of input
        String[] rct = in.readLine().split(" ");

        int nRows = Integer.parseInt(rct[0]);
        int nColumns = Integer.parseInt(rct[1]);
        int nTestCases = Integer.parseInt(rct[2]);

        //Create a 2D char array to store the map
        char[][] map = new char[nRows][nColumns];

        //read the map
        for (int i = 0; i < nRows; i++) {
            String row = in.readLine();
            for (int j = 0; j < nColumns; j++) {
                map[i][j] = row.charAt(j);
            }
        }

        PathFinder solution = new PathFinderClass(map);

        //process the test cases
        for (int t = 0; t < nTestCases; t++) {
            //read the initial position of the player
            String[] initialValues = in.readLine().split(" ");
            int initialRow = Integer.parseInt(initialValues[0]) - 1;
            int initialCol = Integer.parseInt(initialValues[1]) - 1;

            //call the finder method to find the minimum number of moves
            int movesSolution = solution.findPath(initialRow, initialCol);

            //print the solution
            if (movesSolution < 0) System.out.println(STUCK);
            else System.out.println(movesSolution);
        }

        //close the input buffer
        in.close();
    }

}
