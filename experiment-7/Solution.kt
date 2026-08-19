class ListNode(var `val`: Int) {
    var next: ListNode? = null
}

class Solution {
    fun isPalindrome(head: ListNode?): Boolean {
        if (head == null || head.next == null) {
            return true
        }
        var slow = head
        var fast = head
        while (fast?.next != null && fast.next?.next != null) {
            slow = slow?.next
            fast = fast.next?.next
        }
        var prev: ListNode? = null
        var curr = slow?.next
        while (curr != null) {
            val nextNode = curr.next
            curr.next = prev
            prev = curr
            curr = nextNode
        }
        var p1 = head
        var p2 = prev
        var result = true
        while (p2 != null) {
            if (p1?.`val` != p2.`val`) {
                result = false
                break
            }
            p1 = p1.next
            p2 = p2.next
        }
        return result
    }
}

fun main() {
    val solution = Solution()
    val n1 = ListNode(1)
    val n2 = ListNode(2)
    val n3 = ListNode(2)
    val n4 = ListNode(1)
    n1.next = n2
    n2.next = n3
    n3.next = n4
    println(solution.isPalindrome(n1))
}
