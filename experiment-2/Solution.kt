class Solution {
    fun productExceptSelf(nums: IntArray): IntArray {
        val n = nums.size
        val answer = IntArray(n) { 1 }
        for (i in 1 until n) {
            answer[i] = answer[i - 1] * nums[i - 1]
        }
        var right = 1
        for (i in n - 1 downTo 0) {
            answer[i] *= right
            right *= nums[i]
        }
        return answer
    }
}

fun main() {
    val solution = Solution()
    println(solution.productExceptSelf(intArrayOf(1, 2, 3, 4)).contentToString())
    println(solution.productExceptSelf(intArrayOf(-1, 1, 0, -3, 3)).contentToString())
}
