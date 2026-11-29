class MyHashMap() {

    private var arr = IntArray(1000001) { -1 };

    fun put(key: Int, value: Int) {
        arr[key] = value
    }

    fun get(key: Int): Int {
        return arr[key]
    }

    fun remove(key: Int) {
        arr[key] = -1
    }

}
