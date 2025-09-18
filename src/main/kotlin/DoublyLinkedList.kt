package org.example

/**
 * A classic, mutable, generic doubly-linked list with O(1) insertion
 * and removal at both ends. This implementation maintains `head` and
 * `tail` pointers and a cached size.
 *
 * ### Complexity
 * - `pushFront`, `pushBack`, `popFront`, `popBack`, `peekFront`, `peekBack`, `isEmpty`: O(1)
 * - Converting to lists via [toList] or [toReversedList]: O(n)
 *
 * This class is not thread-safe.
 */
class DoublyLinkedList<T>: LinkedList<T> {

    /**
     * Node in a doubly-linked chain.
     * @param E element type
     * @property data element stored in the node
     * @property prev previous node or null if this is the head
     * @property next next node or null if this is the tail
     */
    private class Node<E>(
        var data: E,
        var prev: Node<E>? = null,
        var next: Node<E>? = null
    )

    /** Pointer to the first node in the list, or null when empty. */
    private var head: Node<T>? = null
    /** Pointer to the last node in the list, or null when empty. */
    private var tail: Node<T>? = null
    /** Cached size of the list to avoid O(n) recounts. */
    private var _size: Int = 0

    /** Current number of elements in the list. */
    val size: Int get() = _size

    /**
     * Inserts [data] at the front of the list.
     * Runs in O(1).
     */
    override fun pushFront(data: T) {
        val newNode = Node(data, null, head)
        val oldHead = head
        if (oldHead == null) {  // list was empty
            head = newNode
            tail = newNode
        } else {
            oldHead.prev = newNode
            head = newNode
        }
        _size++
    }

    /**
     * Inserts [data] at the back of the list.
     * Runs in O(1).
     */
    override fun pushBack(data: T) {
        val newNode = Node(data, tail, null)
        val oldTail = tail
        if (oldTail == null) {  // list was empty
            head = newNode
            tail = newNode
        } else {
            oldTail.next = newNode
            tail = newNode
        }
        _size++
    }

    /**
     * Removes and returns the element at the front of the list, or `null` if empty.
     * Runs in O(1).
     */
    override fun popFront(): T? {
        val h = head ?: return null
        val result = h.data
        val next = h.next
        head = next
        if (next == null) {
            tail = null
        } else {
            next.prev = null
        }
        h.next = null
        h.prev = null
        _size--
        return result
    }

    /**
     * Removes and returns the element at the back of the list, or `null` if empty.
     * Runs in O(1).
     */
    override fun popBack(): T? {
        val t = tail ?: return null
        val result = t.data
        val prev = t.prev
        tail = prev
        if (prev == null) { // list becomes empty
            head = null
        } else {
            prev.next = null
        }
        t.next = null
        t.prev = null
        _size--
        return result
    }

    /** Returns the element at the front without removing it, or `null` if empty. */
    override fun peekFront(): T? = head?.data

    /** Returns the element at the back without removing it, or `null` if empty. */
    override fun peekBack(): T? = tail?.data

    /** Returns `true` when the list has no elements. */
    override fun isEmpty(): Boolean = head == null

    // Non-interface helpers for testing, courtesy of gpt-5-thinking

    /**
     * Materializes the list from head to tail as a Kotlin [List].
     * Useful for testing and debugging. O(n).
     */
    fun toList(): List<T> {
        val out = ArrayList<T>(_size)
        var cur = head
        while (cur != null) {
            out.add(cur.data)
            cur = cur.next
        }
        return out
    }

    /**
     * Materializes the list from tail to head as a Kotlin [List].
     * Useful for testing reverse traversal. O(n).
     */
    fun toReversedList(): List<T> {
        val out = ArrayList<T>(_size)
        var cur = tail
        while (cur != null) {
            out.add(cur.data)
            cur = cur.prev
        }
        return out
    }
}