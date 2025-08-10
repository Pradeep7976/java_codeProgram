package codeforces;

import java.util.*;

public class Router {
    int MEM_LIM;
    Queue<RouterObj> queue;
    Set<RouterObj> set;

    public Router(int memoryLimit) {
        this.MEM_LIM = memoryLimit;
        this.queue = new LinkedList<>();
        this.set = new HashSet<>();
    }

    public boolean addPacket(int source, int destination, int timestamp) {
        RouterObj routerObj = new RouterObj(source, destination, timestamp);
        if (this.set.contains(routerObj)) return false;
        if (queue.size() == MEM_LIM) {
            RouterObj obj = queue.poll();
            set.remove(obj);
            queue.add(routerObj);
        } else {
            queue.add(routerObj);
        }
        set.add(routerObj);
        return true;
    }

    public int[] forwardPacket() {
        if (!queue.isEmpty()) {
            RouterObj obj = queue.poll();
            set.remove(obj);
            return new int[]{obj.source, obj.destination, obj.timestamp};
        } else {
            return new int[0];
        }
    }

    public int getCount(int destination, int startTime, int endTime) {
        int count = 0;
        Map<Integer, Integer> mp = new HashMap<>();
//        mp.sub
        for (RouterObj obj : this.queue) {
            if (obj.destination == destination && obj.timestamp >= startTime && obj.timestamp <= endTime) {
                count++;
            }
        }
        return count;
    }
}
