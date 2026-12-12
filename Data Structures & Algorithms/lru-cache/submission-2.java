class LRUCache {
    int capacity;
    HashMap<Integer, Integer> map;
    Queue<Integer> queue;
    public LRUCache(int capacity) {
        map = new HashMap<>();
        queue = new LinkedList<>();
        this.capacity = capacity;
    }
    
    public int get(int key) {
        if(map.containsKey(key)) {
            queue.remove(key);
            queue.add(key);
            return map.get(key);
        }
        return -1;
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key)){
            map.put(key, value);
            queue.remove(key);
            queue.add(key);
            return;
        }
        
        if(map.size() == capacity) {
            map.remove(queue.poll());
        }
        map.put(key, value);
        queue.add(key);
    }
}
