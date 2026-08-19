class Solution {
    fun containsNearbyDuplicate(nums: IntArray, k: Int): Boolean {
        val seen = HashMap<Int, Int>()
        for (i in nums.indices) {
            if (seen.containsKey(nums[i]) && i - seen[nums[i]]!! <= k) {
                return true
            }
            seen[nums[i]] = i
        }
        return false
    }
}

fun main() {
    val solution = Solution()
    println(solution.containsNearbyDuplicate(intArrayOf(1, 2, 3, 1), 3))
    println(solution.containsNearbyDuplicate(intArrayOf(1, 0, 1, 1), 1))
    println(solution.containsNearbyDuplicate(intArrayOf(1, 2, 3, 1, 2, 3), 2))
}
