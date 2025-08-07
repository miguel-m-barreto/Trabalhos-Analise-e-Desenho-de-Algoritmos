import java.util.Objects;

public class DirectConnection {

    private int destin;

    private int capacity;

    public DirectConnection(int destin, int capacity) {
        this.capacity = capacity;
        this.destin = destin;
    }

    public int getDestin() {
        return destin;
    }

    public int getCapacity() {
        return capacity;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DirectConnection that)) return false;
        return destin == that.destin;
    }
}
