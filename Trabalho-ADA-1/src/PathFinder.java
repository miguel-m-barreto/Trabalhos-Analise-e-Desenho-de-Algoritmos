package Trabalho;
// This is a class named "PathFinder" which contains methods to calculate 
// the minimum time taken to move through a route with different items.
public class PathFinder {
    private final int EMPTY = 0; // No item
    private final int HARP = 1; // Having an Harp
    private final int POTION = 2; // Having a Potion
    private final int CLOAK = 3; // Having a Cloak
    private final int HARP_USE_COST = 4;
    private final int POTION_USE_COST = 5;
    private final int CLOAK_USE_COST = 6;
    private final String route; // the path to pass
    private final int routeLength;
    private int[][] time; // dynamic programming array to store the minimum time taken to reach the end of
    // the route

    /**
     * Constructor of the PathFinder class
     *
     * @param routeLength
     * @param route
     */
    public PathFinder(int routeLength, String route) {
        this.routeLength = routeLength;

        int NUM_ITEMS = 4;
        time = new int[this.routeLength + 1][NUM_ITEMS];// initialize the time array with routelength and NUM_ITEMS

        this.route = route;

        // base cases
        time[0][EMPTY] = 0;
        time[0][HARP] = Integer.MAX_VALUE;
        time[0][POTION] = Integer.MAX_VALUE;
        time[0][CLOAK] = Integer.MAX_VALUE;
    }

    /**
     * calculate the minimum time to pass the route
     *
     * @return minimum time to pass the given route
     */
    public int result() {

        // for that runs each plot of the route
        for (int i = 1; i < routeLength + 1; i++) {
            char c = route.charAt(i - 1);

            char c1 = i - 2 >= 0 ? route.charAt(i - 2) : ' ';

            switch (c) {
                case 'e':
                    emptyMove(i);
                    break;
                case 'h':
                    harpMove(i, c, c1);
                    break;
                case 'p':
                    potionMove(i, c, c1);
                    break;
                case 'c':
                    cloakMove(i, c, c1);
                    break;
                case '3':
                    dogMove(i);
                    break;
                case 't':
                    trollMove(i);
                    break;
                case 'd':
                    dragonMove(i);
                    break;
            }
        }

        int minItem = Math.min(Math.min(time[routeLength][EMPTY], time[routeLength][HARP]),
        Math.min(time[routeLength][POTION], time[routeLength][CLOAK]));
        return minItem;
    }

    /**
     * Update other possibilities (having an item)
     * If we already have an item, then we can move to the current point
     * with it costing 3 time units
     * Otherwise, we need to pick up the item
     * The current is empty so there is no item to pick
     *
     * @param i    //index
     * @param ITEM
     */
    private void updatePossibility(int i, int ITEM) {
        if (time[i - 1][ITEM] < Integer.MAX_VALUE)
            time[i][ITEM] = time[i - 1][ITEM] + 3;
        else
            time[i][ITEM] = time[i - 1][ITEM];
    }

    /**
     * calculate the minimum time of passing the plot with an item
     * minimum time of all the items from last move
     *
     * @param i //index
     * @return minimum time from the item possibilities
     */
    private int lastMinItemTime(int i) {
        return Math.min(time[i - 1][HARP], Math.min(time[i - 1][POTION], time[i - 1][CLOAK]));
    }

    /**
     * Updates the empty possibility
     * it is used anytime the current plot != creature
     *
     * @param i //index
     */
    private void emptyAux(int i) {
        int minItemTime = lastMinItemTime(i);
        // If we have already reached the previous point with no item, then we can just
        // move to the current point with no item as well
        if (time[i - 1][EMPTY] < Integer.MAX_VALUE)
            time[i][EMPTY] = time[i - 1][EMPTY] + 1;
        // Otherwise, we need to calculate the minimum time taken to reach the current
        // point without any item
        else
            time[i][EMPTY] = minItemTime + 2;
    }

    /**
     * This method calculates the time taken
     * to move through an empty plot
     *
     * @param i //index
     */
    private void emptyMove(int i) {
        emptyAux(i);

        // no Item to pick

        updatePossibility(i, HARP);
        updatePossibility(i, POTION);
        updatePossibility(i, CLOAK);
    }

    /**
     * Updates the possibility of moving through a plot
     * while carrying an item
     *
     * @param i        //index
     * @param c        //current plot
     * @param previous //previous plot
     * @param ITEM
     */
    private void itemMove(int i, char c, char previous, int ITEM) {
        int minItemTime = lastMinItemTime(i);

        if (previous != c && previous != 'e' && previous != ' ') {
            if (time[i - 1][EMPTY] < Integer.MAX_VALUE)
                time[i][ITEM] = Math.min(time[i - 1][EMPTY], minItemTime) + 2; // pick item

            else
                time[i][ITEM] = minItemTime + 3; // pick item dropping an item

        } else
            time[i][ITEM] = Math.min(time[i - 1][EMPTY], minItemTime) + 2;// continue with item

    }

    /**
     * This method calculates the time cost
     * to move through plot with harp
     *
     * @param i        //index
     * @param c        //current plot
     * @param previous //previous plot
     */
    private void harpMove(int i, char c, char previous) {
        emptyAux(i);

        itemMove(i, c, previous, HARP);

        updatePossibility(i, POTION);
        updatePossibility(i, CLOAK);
    }

    /**
     * This method calculates the time cost
     * to move through plot with potion
     *
     * @param i        //index
     * @param c        //current plot
     * @param previous //previous plot
     */
    private void potionMove(int i, char c, char previous) {
        emptyAux(i);

        itemMove(i, c, previous, POTION);

        updatePossibility(i, HARP);
        updatePossibility(i, CLOAK);
    }

    /**
     * This method calculates the time cost
     * to move through plot with cloak
     *
     * @param i        //index
     * @param c        //current plot
     * @param previous //previous plot
     */
    private void cloakMove(int i, char c, char previous) {
        emptyAux(i);

        itemMove(i, c, previous, CLOAK);

        updatePossibility(i, HARP);
        updatePossibility(i, POTION);
    }

    /**
     * update the current move with the cost of the enemy encounter
     *
     * @param i    //index
     * @param ITEM
     * @param cost
     */
    private void enemyAux(int i, int ITEM, int cost) {
        if (time[i - 1][ITEM] < Integer.MAX_VALUE)
            time[i][ITEM] = time[i - 1][ITEM] + cost;
        else
            time[i][ITEM] = time[i - 1][ITEM];
    }

    /**
     * update the possibilities when facing a 3-headed dog
     *
     * @param i //index
     */
    private void dogMove(int i) {
        // fight with harp
        // if fight with harp, add 4 time units
        enemyAux(i, HARP, HARP_USE_COST);

        // fight with Potion
        // if fight with potion, add 5 time units
        enemyAux(i, POTION, POTION_USE_COST);

        // fight with cloak
        // if fight with cloak, add 6 time units
        enemyAux(i, CLOAK, CLOAK_USE_COST);

        // update other values to impossible value
        time[i][EMPTY] = Integer.MAX_VALUE;
    }

    /**
     * update the possibilities when facing a troll
     *
     * @param i //index
     */
    private void trollMove(int i) {
        // fight with Potion
        // if fight with potion, add 5 time units
        enemyAux(i, POTION, POTION_USE_COST);

        // fight with cloak
        // if fight with cloak, add 6 time units
        enemyAux(i, CLOAK, CLOAK_USE_COST);

        // update other values to impossible value
        time[i][EMPTY] = Integer.MAX_VALUE;
        time[i][HARP] = Integer.MAX_VALUE;
    }

    /**
     * update the possibilities when facing a dragon
     *
     * @param i //index
     */
    private void dragonMove(int i) {
        // fight with cloak
        // if fight with cloak, add 6 time units
        enemyAux(i, CLOAK, CLOAK_USE_COST);

        // update other values to impossible value
        time[i][EMPTY] = Integer.MAX_VALUE;
        time[i][HARP] = Integer.MAX_VALUE;
        time[i][POTION] = Integer.MAX_VALUE;
    }
}