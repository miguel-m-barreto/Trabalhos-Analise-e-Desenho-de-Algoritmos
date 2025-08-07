public class MaxNumCarved {
    protected int max;

    public MaxNumCarved () {
        max = Integer.MIN_VALUE;
    }

    public int isMax (int number) {
        if (max < number) {
            max = number;
        }
        return max;
    }

    public int getMax(){
        return max;
    }
}
