class Solution {
    fun average(salary: IntArray): Double {

        val min = salary.min()
        val max = salary.max()

        val sum = salary.sum() - min - max

        val n = salary.size - 2

        return sum.toDouble() / n
    }
}
