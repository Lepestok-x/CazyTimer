package org.example.fifo_time;

import java.util.ArrayDeque;
import java.util.Queue;

public class FifoTime {
    private final Queue<Integer> queue = new ArrayDeque<>();
    public void offerTime(String minute, String hour) {
        int minutes = Integer.parseInt(minute);
        int hours = Integer.parseInt(hour);
        queue.offer(minutes);
        if(hours > 0) queue.offer(hours);
    }

    public int minutes() {
       Integer minute = queue.poll();
       return minute != null ? minute : -1;
    }
    public int hours() {
        Integer hour = queue.poll();
        return hour != null ? hour : -1;
    }

    public Queue<Integer> getQueue() {
        return queue;
    }
}
