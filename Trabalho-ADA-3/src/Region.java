public class Region {
    private final int population;
    private final int departureCapacity;

    public Region(int population, int departureCapacity) {
        this.population = population;
        this.departureCapacity = departureCapacity;
    }

    public int getPopulation() {
        return this.population;
    }

    public int getDepartureCapacity() {
        return this.departureCapacity;
    }

    @Override
    public String toString() {
        return "(population="+population+", departureCapacity="+departureCapacity+')';
    }
}
