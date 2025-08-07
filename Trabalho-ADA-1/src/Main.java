package Trabalho;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(in.readLine()); // number of test cases

        // copy route given the number of tests wanted
        while (t > 0) {
            String route = in.readLine();
            int routeLength = route.length();

            PathFinder pathFinder = new PathFinder(routeLength, route);

            int minTime = pathFinder.result();

            System.out.println(minTime);
            
            t--;
        }
    }
}