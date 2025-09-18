package org.example

/**
 * Reverses the contents of a [LinkedListStack] in-place using a temporary [LinkedListQueue].
 *
 * Runs in O(n) time with O(n) extra space.
 *
 * @param s the stack to reverse; modified in place
 */
fun <T> reverseStack(s: LinkedListStack<T>) {
    val q = LinkedListQueue<T>()
    while (!s.isEmpty()) q.enqueue(s.pop()!!)   // stack -> queue (top to front)
    while (!q.isEmpty()) s.push(q.dequeue()!!)  // queue -> stack (front to top) => reversed
}

/**
 * Checks whether a string has balanced parentheses, brackets, and braces.
 *
 * Only the characters `()[]{}` are allowed; any other character results in `false`.
 *
 * @param s the input string
 * @return true if valid and balanced, false otherwise
 */
fun isValidParentheses(s: String): Boolean {
    val stack = LinkedListStack<Char>()
    val match = mapOf(')' to '(', ']' to '[', '}' to '{')

    for (c in s) {
        when (c) {
            '(', '[', '{' -> stack.push(c)
            ')', ']', '}' -> {
                val top = stack.pop() ?: return false
                if (top != match[c]) return false
            }
            else -> return false
        }
    }
    return stack.isEmpty()
}

/**
 * Produces a copy of a [LinkedListStack] without disturbing the original order.
 *
 * Uses a [LinkedListQueue] and temporary transfers to preserve the original stack.
 *
 * @param original the stack to copy
 * @return a new stack with the same contents but distinct instance
 */
fun <T> copyStack(original: LinkedListStack<T>): LinkedListStack<T> {
    val q = LinkedListQueue<T>()
    val copy = LinkedListStack<T>()

    while (!original.isEmpty()) q.enqueue(original.pop()!!)
    while (!q.isEmpty()) original.push(q.dequeue()!!)
    while (!original.isEmpty()) q.enqueue(original.pop()!!)
    while (!q.isEmpty()) {
        val x = q.dequeue()!!
        original.push(x)
        copy.push(x)
    }
    return copy
}

/**
 * Removes and returns a slice `[i, j)` of elements from a stack by index (0 = bottom).
 *
 * Elements in the slice are returned in a new stack, preserving order such that popping yields
 * elements from the top of the slice down. Elements outside the slice remain in the original stack.
 *
 * Indices are clamped into valid bounds. If `i >= j`, the operation is a no-op and an empty stack is returned.
 *
 * @param s the stack to splice (modified in place)
 * @param iRaw start index (inclusive, from bottom)
 * @param jRaw end index (exclusive, from bottom)
 * @return a new stack containing the removed slice
 */
fun spliceStack(s: LinkedListStack<Int>, iRaw: Int, jRaw: Int): LinkedListStack<Int> {
    val nTemp = LinkedListStack<Int>()
    var n = 0

    while (!s.isEmpty()) { nTemp.push(s.pop()!!); n++ }

    if (n == 0) return LinkedListStack()

    val i = iRaw.coerceIn(0, n)
    val j = jRaw.coerceIn(0, n)

    if (i >= j) {
        while(!nTemp.isEmpty()) s.push(nTemp.pop()!!)
        return LinkedListStack()
    }

    val out = LinkedListStack<Int>()
    val keep = LinkedListQueue<Int>()

    var idx = 0

    while (!nTemp.isEmpty()) {
        val x = nTemp.pop()!!
        if (idx in i until j) {
            out.push(x)
        } else {
            keep.enqueue(x)
        }
        idx++
    }

    while (!keep.isEmpty()) s.push(keep.dequeue()!!)

    return out
}