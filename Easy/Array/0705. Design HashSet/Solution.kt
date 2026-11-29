class MyHashSet() {

    private var arr = BooleanArray(1000001)

    fun add(key: Int) {
        arr[key] = true
    }

    fun remove(key: Int) {
        arr[key] = false
    }

    fun contains(key: Int): Boolean {
        return arr[key]
    }

}
