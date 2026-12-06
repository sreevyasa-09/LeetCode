class MyHashMap {

    int values[];
    boolean exists[];

    public MyHashMap() {
        values = new int[10000001];
        exists = new boolean[10000001];
    }
    
    public void put(int key, int value) {
        values[key] = value;
        exists[key] = true;
    }
    
    public int get(int key) {
        if(exists[key]){
            return values[key];
        }
        return -1;
    }
    
    public void remove(int key) {
        exists[key] = false;
    }
}

/**
 * Your MyHashMap object will be instantiated and called as such:
 * MyHashMap obj = new MyHashMap();
 * obj.put(key,value);
 * int param_2 = obj.get(key);
 * obj.remove(key);
 */