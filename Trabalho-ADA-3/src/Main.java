import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));

        String[] input = in.readLine().split(" ");

        int nRegions = Integer.parseInt(input[0]);
        int nDirectLinks = Integer.parseInt(input[1]);

        Network network = new Network(nRegions);

        for (int i = 0; i < nRegions; i++) {
            String[] popAndDep = in.readLine().split(" ");
            int population = Integer.parseInt(popAndDep[0]);
            int departureCapacity = Integer.parseInt(popAndDep[1]);
            network.addRegion(population, departureCapacity);
        }

        for (int i = 0; i < nDirectLinks; i++) {
            String[] directLink = in.readLine().split(" ");
            int r1 = Integer.parseInt(directLink[0]);
            int r2 = Integer.parseInt(directLink[1]);
            network.addConnection(r1, r2);
        }

        int safeRegion = Integer.parseInt(in.readLine().split(" ")[0]);

        // solução

        int solution = network.edmondsKarp(safeRegion);
        System.out.println(solution);

        // close the input buffer
        in.close();

    }
}