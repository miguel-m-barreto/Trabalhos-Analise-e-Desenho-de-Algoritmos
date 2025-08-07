import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Network {

    private Region[] regions;
    private List<DirectConnection>[] directConnections;
    private int pos = 1;
    private final int nRegions;

    @SuppressWarnings("unchecked")
    public Network(int nRegions) {
        this.nRegions = nRegions;
        regions = new Region[2 * nRegions + 2];
        directConnections = new List[2* nRegions + 2];
        for (int i = 0; i < 2 * nRegions + 2; i++) {
            directConnections[i] = new LinkedList<>();
        }
    }

    public void addRegion(int population, int departureCapacity) {
        regions[2 * pos] = new Region(population, departureCapacity);
        regions[2 * pos + 1] = new Region(0, Integer.MAX_VALUE);
        directConnections[2 * pos].add(new DirectConnection(2 * pos + 1, departureCapacity));
        pos++;
    }

    public void addConnection(int r1, int r2) {
        directConnections[2 * r1 + 1].add(new DirectConnection(2 * r2, Integer.MAX_VALUE));
        directConnections[2 * r2 + 1].add(new DirectConnection(2 * r1,Integer.MAX_VALUE));
    }

    public void buildNetwork() {
        regions[0] = new Region(0, Integer.MAX_VALUE);
        for (int i = 1; i <= nRegions;i++) {
            directConnections[0].add(new DirectConnection(2 * i, regions[2*i].getPopulation()));
        }

        for (int i = 0; i < 2 * nRegions + 2; i++) {
            for (DirectConnection connection : directConnections[i]) {
                int destin = connection.getDestin();
                DirectConnection inverse = new DirectConnection(i, 0);
                if (!directConnections[destin].contains(inverse))
                    directConnections[destin].add(inverse);
            }

        }

    }

    public int edmondsKarp(int safeRegion) {
        buildNetwork();
        int[][] flow = new int[2 * nRegions + 2][2 * nRegions + 2];
        int[] via = new int[2 * nRegions + 2];

        int flowValue = 0;
        int increment;

        while ((increment = findPath(2 * nRegions + 2, flow, 0, 2 * safeRegion, via)) != 0) {
            flowValue += increment;

            int node = 2 * safeRegion;
            while (node != 0) {
                int origin = via[node];
                flow[origin][node] += increment;
                flow[node][origin] -= increment;
                node = origin;
            }
        }
        return flowValue;
    }

    public int findPath(int numNodes, int[][] flow, int source, int sink, int[] via) {
        Queue<Integer> waiting = new LinkedList<>();
        boolean[] found = new boolean[numNodes];
        int[] pathIncr = new int[numNodes];

        waiting.add(source);
        found[source] = true;
        via[source] = source;
        pathIncr[source] = Integer.MAX_VALUE;

        do {
            int origin = waiting.remove();
            for (DirectConnection connection : directConnections[origin]) {
                int destin = connection.getDestin();
                int capacity = connection.getCapacity();
                int residue = capacity - flow[origin][destin];
                if (!found[destin] && residue > 0) {
                    via[destin] = origin;
                    pathIncr[destin] = Math.min(pathIncr[origin], residue);
                    if (destin == sink)
                        return pathIncr[destin];
                    waiting.add(destin);
                    found[destin] = true;
                }
            }
        } while (!waiting.isEmpty());

        return 0;
    }
}




