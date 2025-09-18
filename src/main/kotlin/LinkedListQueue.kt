package org.example

/**
 * A queue (FIFO) implementation backed by a [DoublyLinkedList].
 *
 * Enqueue operations append at the back, and dequeue operations
 * remove from the front, each in O(1) time.
 *
 * This class is not thread-safe.
 *
 * @param T the type of elements held in this queue
 */
class LinkedListQueue<T>(
    private val list: DoublyLinkedList<T> = DoublyLinkedList()
) : Queue<T> {

    /** Adds [data] to the back of the queue. */
    override fun enqueue(data: T) = list.pushBack(data)

    /** Removes and returns the element at the front, or `null` if the queue is empty. */
    override fun dequeue(): T? = list.popFront()

    /** Returns the element at the front without removing it, or `null` if empty. */
    override fun peek(): T? = list.peekFront()

    /** Returns `true` when the queue has no elements. */
    override fun isEmpty(): Boolean = list.isEmpty()

    // Non-interface helpers for testing, courtesy of gpt-5-thinking

    /**
     * Converts the queue into a [List], preserving order from front to back.
     * Useful for testing and debugging. O(n).
     */
    fun toList(): List<T>  = toList()

    /** Current number of elements in the queue. */
    val size: Int get() = list.size
}