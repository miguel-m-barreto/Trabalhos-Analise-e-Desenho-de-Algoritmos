import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {

    public static void main(String[] args) throws IOException {
        MaxNumCarved max = new MaxNumCarved();
        
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));

        int count = Integer.parseInt(in.readLine().trim());
       
        while (count > 0) {
        	String numbers = in.readLine().trim();

            String[] nums = numbers.split(" ");
                        
            for (int i = 1; i < nums.length; i++) {
                max.isMax(Integer.parseInt(nums[i]));
            }

            count--;
        }
        in.close();
        
        System.out.println(max.getMax());
    }

}