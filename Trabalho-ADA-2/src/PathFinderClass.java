import java.util.LinkedList;
import java.util.Queue;

public class PathFinderClass implements PathFinder {
    //the four possible directions to move
    private final int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    private final char[][] map; //the map to be used
    private final int numRows;//number of rows of the map
    private final int numCols;//number of columns of the map

    //Constants for the characters in the map
    private final char HOLE = 'H';
    private final char WALL = 'O';

    //constructor
    public PathFinderClass(char[][] map) {
        this.map = map;
        this.numRows = map.length;
        this.numCols = map[0].length;
    }

    /**
     * Given an initial position (initialRow, initialCol), the method finds the shortest path
     * to reach a hole 'H' on the map. The algorithm we used, uses a BFS (Breadth-First Search) approach
     * to explore all reachable cells from the initial position, while keeping track of the
     * visited cells and the number of moves required to reach each cell.
     *
     * @param initialRow the row index of the initial position (0-based)
     * @param initialCol the column index of the initial position (0-based)
     * @return the minimum number of moves required to reach a hole 'H', or -1 if no path is found
     */


    public int findPath(int initialRow, int initialCol) {
        //queue to store the cells to be visited
        Queue<int[]> queue = new LinkedList<>();

        //a 2D boolean array to keep track of the visited cells
        boolean[][] visited = new boolean[numRows][numCols];

        //add the initial cell to the queue and mark it as visited
        queue.add(new int[]{initialRow, initialCol});
        visited[initialRow][initialCol] = true;

        //the cost of the path, set to 0 initially
        int[][] cost = new int[numRows][numCols];
        cost[initialRow][initialCol] = 0;

        //while the queue is not empty (while there are cells to be visited)
        while (!queue.isEmpty()) {
            //get the current cell from the queue
            int[] current = queue.remove();
            int row = current[0];
            int col = current[1];

            //if the current cell is a hole, return the cost
            if (map[row][col] == HOLE) {
                return cost[row][col];
            }

            //for each of the four possible directions
            for (int[] dir : directions) {
                //get the new row and column values
                int newRow = row + dir[0];
                int newCol = col + dir[1];

                //while the new cell is valid and not a wall
                //keep moving in the same direction
                while (isValid(newRow, newCol) && map[newRow][newCol] != WALL) {
                    if (map[newRow][newCol] == HOLE) {
                        return cost[row][col] + 1;
                    }

                    newRow += dir[0];
                    newCol += dir[1];
                }
                //the new cell is either a wall or out of bounds

                if (!isValid(newRow, newCol)) {
                    continue;
                }

                //move back one step to the last valid cell
                newRow -= dir[0];
                newCol -= dir[1];

                //if the new cell is not visited
                //add it to the queue and mark it as visited
                //set the cost to the cost of the current cell + 1
                //since we moved one step to reach the new cell from the current cell
                //and we are exploring the neighbours of the current cell
                if (!visited[newRow][newCol]) {
                    queue.add(new int[]{newRow, newCol});
                    visited[newRow][newCol] = true;
                    cost[newRow][newCol] = cost[row][col] + 1;
                }

            }
        }

        //if no path is found, return -1
        return -1;
    }

    private boolean isValid(int newRow, int newCol) {
        return newRow >= 0 && newCol >= 0 && newRow < numRows && newCol < numCols;
    }
}


