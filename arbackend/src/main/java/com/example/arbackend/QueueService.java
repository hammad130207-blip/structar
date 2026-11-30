package com.example.arbackend;

import java.util.*;

public class QueueService {
    private final Deque<Integer> queue = new ArrayDeque<>();

    public Map<String, Object> enqueue(int value) {
        queue.addLast(value);
        return result("enqueue", value);
    }

    public Map<String, Object> dequeue() {
        if (queue.isEmpty()) {
            Map<String, Object> r = result("dequeue", null);
            r.put("error", "Queue is empty");
            return r;
        }
        return result("dequeue", queue.pollFirst());
    }

    public Map<String, Object> state() {
        return result("state", null);
    }

    private Map<String, Object> result(String op, Integer value) {
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("operation", op);
        r.put("value", value);
        r.put("queue", new ArrayList<>(queue)); // front first
        r.put("size", queue.size());
        return r;
    }
}