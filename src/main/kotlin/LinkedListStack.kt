package org.example

/**
 * A stack (LIFO) implementation backed by a [DoublyLinkedList].
 *
 * Push and pop are mapped to operations at the front of the list,
 * so all operations run in O(1) time.
 *
 * This class is not thread-safe.
 *
 * @param T the type of elements held in this stack
 */
class LinkedListStack<T>(
    private val list: DoublyLinkedList<T> = DoublyLinkedList(),
) : Stack<T> {

    /** Pushes [data] onto the top of the stack. */
    override fun push(data: T) = list.pushFront(data)

    /** Removes and returns the element at the top, or `null` if the stack is empty. */
    override fun pop(): T? = list.popFront()

    /** Returns the element at the top without removing it, or `null` if empty. */
    override fun peek(): T? = list.peekFront()

    /** Returns `true` if the stack has no elements. */
    override fun isEmpty(): Boolean = list.isEmpty()

    // Non-interface helpers for testing, courtesy of gpt-5-thinking

    /**
     * Converts the stack to a [List], with the head of the stack
     * as the first element. Useful for tests and debugging.
     */
    fun toList(): List<T>  = toList()

    /** Current number of elements in the stack. */
    val size: Int get() = list.size
}