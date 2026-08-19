import java.util.ArrayDeque

class Solution {
    fun largestRectangleArea(heights: IntArray): Int {
        val stack = ArrayDeque<Int>()
        var maxArea = 0
        val n = heights.size
        for (i in 0..n) {
            val currentHeight = if (i == n) 0 else heights[i]
            while (!stack.isEmpty() && heights[stack.peek()] > currentHeight) {
                val h = heights[stack.pop()]
                val w = if (stack.isEmpty()) i else i - stack.peek() - 1
                val area = h * w
                if (area > maxArea) {
                    maxArea = area
                }
            }
            stack.push(i)
        }
        return maxArea
    }
}

fun main() {
    val solution = Solution()
    println(solution.largestRectangleArea(intArrayOf(2, 1, 5, 6, 2, 3)))
    println(solution.largestRectangleArea(intArrayOf(2, 4)))
}
