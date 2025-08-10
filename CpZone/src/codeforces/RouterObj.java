package codeforces;

import java.util.Objects;

public class RouterObj {
    public int source;
    public int destination;
    public int timestamp;

    public RouterObj(int source, int destination, int timestamp) {
        this.source = source;
        this.destination = destination;
        this.timestamp = timestamp;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        RouterObj routerObj = (RouterObj) o;
        return source == routerObj.source && destination == routerObj.destination && timestamp == routerObj.timestamp;
    }

    @Override
    public int hashCode() {
        return Objects.hash(source, destination, timestamp);
    }
}
