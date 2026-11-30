package com.example.arbackend;

import java.util.*;

public class LinkedListService {
    private static class Node {
        int val; Node next;
        Node(int v) { val = v; }
    }

    private Node head;

    public Map<String, Object> insertHead(int v) {
        Node n = new Node(v);
        n.next = head;
        head = n;
        return result("insertHead", v);
    }

    public Map<String, Object> insertTail(int v) {
        Node n = new Node(v);
        if (head == null) head = n;
        else {
            Node c = head;
            while (c.next != null) c = c.next;
            c.next = n;
        }
        return result("insertTail", v);
    }

    public Map<String, Object> delete(int v) {
        if (head != null && head.val == v) {
            head = head.next;
            return result("delete", v);
        }
        Node c = head;
        while (c != null && c.next != null && c.next.val != v) c = c.next;
        if (c == null || c.next == null) {
            Map<String, Object> r = result("delete", v);
            r.put("error", "Value not found");
            return r;
        }
        c.next = c.next.next;
        return result("delete", v);
    }

    public Map<String, Object> state() { return result("state", null); }

    private Map<String, Object> result(String op, Integer value) {
        List<Integer> nodes = new ArrayList<>();
        for (Node c = head; c != null; c = c.next) nodes.add(c.val);
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("operation", op);
        r.put("value", value);
        r.put("list", nodes); // head first
        r.put("size", nodes.size());
        return r;
    }
}