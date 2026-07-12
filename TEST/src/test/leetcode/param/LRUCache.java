package test.leetcode.param;

import java.util.HashMap;
import java.util.Map;

public class LRUCache {
    class Node
    {
        int key;
        int val;
        Node prev;
        Node next;

        Node(int key, int val)
        {
            this.key = key;
            this.val = val;
        }
    }
    int capacity;
    private final Map<Integer,Node> map;
    private final Node head;
    private final Node tail;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.map = new HashMap<>();
        this.head = new Node(0,0);
        this.tail = new Node(0, 0);
        head.next = tail;
        tail.prev = head;
    }
    public void addNode(Node node)
    {
        node.prev.next = node.next;
        node.next.prev = node.prev;
        head.next = node;
        tail.prev= node;
    }
    public void deleteNode(Node node)
    {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }
    public void moveToHead(Node node)
    {
        deleteNode(node);
        addNode(node);
    }
    public int get(int key)
    {
        if(!map.containsKey(key)){return -1;}
        Node node = map.get(key);
        addNode(node);
        return node.val;
    }
    public void put(int key, int val)
    {
        if (map.containsKey(key)) {
            // Key exists: update value and move to head
            Node node = map.get(key);
            node.val = val;
            moveToHead(node);
        } else {
            // New key: create a new node
            Node newNode = new Node(key, val);
            map.put(key, newNode);
            addNode(newNode);

            // If we exceeded capacity, evict the LRU node (the one before tail)
            if (map.size() > capacity) {
                Node lruNode = tail.prev;
                deleteNode(lruNode);     // Remove from linked list
                map.remove(lruNode.key); // Remove from HashMap
            }
        }
    }
}
