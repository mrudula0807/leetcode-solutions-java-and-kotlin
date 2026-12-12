class Solution {
    fun distanceBetweenBusStops(distance: IntArray, start: Int, destination: Int): Int {

        val left = minOf(start, destination)
        val right = maxOf(start, destination)

        val total = distance.sum()
        var clockwise = 0

        for(i in left until right){
            clockwise += distance[i]
        }

        return minOf(clockwise, total - clockwise)
    }
}
