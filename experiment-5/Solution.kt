import java.util.ArrayDeque

class MyQueue() {
    private val inbox = ArrayDeque<Int>()
    private val outbox = ArrayDeque<Int>()

    private fun transfer() {
        if (outbox.isEmpty()) {
            while (!inbox.isEmpty()) {
                outbox.push(inbox.pop())
            }
        }
    }

    fun push(x: Int) {
        inbox.push(x)
    }

    fun pop(): Int {
        transfer()
        return outbox.pop()
    }

    fun peek(): Int {
        transfer()
        return outbox.peek()
    }

    fun empty(): Boolean {
        return inbox.isEmpty() && outbox.isEmpty()
    }
}

fun main() {
    val q = MyQueue()
    q.push(1)
    q.push(2)
    println(q.peek())
    println(q.pop())
    println(q.empty())
}
