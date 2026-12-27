class LRUCache {
    class Node {
        int key;
        int val;
        Node prev;
        Node next;
        public Node(int key, int val) {
            this.key = key;
            this.val = val;
            this.prev = null;
            this.next = null;
        }
    }

    private int cap;
    private HashMap<Integer, Node> cache;
    private Node first;
    private Node last;
    // first is recently used and last is least revently used
    public LRUCache(int capacity) {
        this.cap = capacity;
        this.cache = new HashMap<>();
        this.first = new Node(-1, -1);
        this.last = new Node(-1, -1);
        first.next = last;
        last.prev = first;
    }

    public int get(int key) {
        if (!cache.containsKey(key)) {
            return -1;
        }

        Node node = cache.get(key);
        remove(node);
        insert(node);
        return node.val;
    }

    private void remove(Node x) {
        Node prev = x.prev;
        Node next = x.next;
        prev.next = next;
        next.prev = prev;
    }

    private void insert(Node x) {
        Node oldFirst = this.first.next;
        this.first.next = x;
        oldFirst.prev = x;
        x.next = oldFirst;
        x.prev = this.first;
    }
    
    public void put(int key, int value) {
        if (cache.containsKey(key)) {
            Node x = cache.get(key);
            remove(x);
        }
        Node node = new Node(key, value);
        cache.put(key, node);
        insert(node);

        if (cache.size() > cap) {
            Node lru = this.last.prev;
            remove(lru);
            cache.remove(lru.key);
        }
        
    }
}
