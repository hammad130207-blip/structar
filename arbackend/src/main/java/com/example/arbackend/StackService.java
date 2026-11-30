package com.example.arbackend;

import java.util.*;

public class StackService {
    private final Deque<Integer> stack = new ArrayDeque<>();

    public Map<String, Object> push(int value) {
        stack.push(value);
        return result("push", value);
    }

    public Map<String, Object> pop() {
        if (stack.isEmpty()) {
            Map<String, Object> r = result("pop", null);
            r.put("error", "Stack is empty");
            return r;
        }
        int value = stack.pop();
        return result("pop", value);
    }
    public Map<String, Object> state() {
    return result("state", null);
}

    private Map<String, Object> result(String op, Integer value) {
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("operation", op);
        r.put("value", value);
        List<Integer> bottomToTop = new ArrayList<>(stack);
        Collections.reverse(bottomToTop);
        r.put("stack", bottomToTop);
        r.put("size", stack.size());
        return r;
    }
}