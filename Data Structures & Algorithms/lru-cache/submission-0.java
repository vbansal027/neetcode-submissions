class LRUCache {

    private final int capacity;
    private final Map<Integer, Node> map;
    private Node head;
    private Node tail;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.map = new HashMap<Integer, Node>();
    }
    
    public int get(int key) {
        if (this.map.containsKey(key)) {
            Node k = this.map.get(key);
            this.moveToHead(k);
            return this.head.val;
        } else {
            return -1;
        }
    }
    
    public void put(int key, int value) {
        
        // either key already exists, in that case update value and move to head

        // else if new key, then add to head and see if need to delete

        if (this.map.containsKey(key)) {

            Node k = this.map.get(key);
            k.val = value;
            this.moveToHead(k);

        } else {
            Node latest = this.insertAtHead(key, value);
            this.map.put(key, latest);

            if (this.map.size() > this.capacity) {
                Node deleted = this.deleteTail();
                this.map.remove(deleted.key);
            }
        }

        return;
    }

    private Node deleteTail() {

        if (tail == null) {
            return null;
        }

        Node deleted = tail;

        if (head == tail) {
            tail = head = null;
            return deleted;
        }

        tail.prev.next = null;
        tail = tail.prev;

        return deleted;
    }

    private Node insertAtHead(int key, int val) {

        Node latest = new Node(key, val);

        if (head == null) {
            head = tail = latest;
        }

        latest.next = head;
        head.prev = latest;
        head = latest;

        return latest;

    }

    private void moveToHead(Node k) {

        if (k == head) {
            return;
        }

        if (k == tail) {
            tail = k.prev;
            tail.next = null;
        } else {
            k.prev.next = k.next;
            k.next.prev = k.prev;
        }

        k.next = head;
        head.prev = k;
        head = k;
        return;
    }

    private class Node {
        Node prev;
        Node next;
        int key;
        int val;

        Node (int key, int val) {
            this.prev = null;
            this.next = null;
            this.key = key;
            this.val = val;
        }
    }
}
