package org.example

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

/**
 * Unit tests for [LinkedListQueue]. Validates empty behavior,
 * FIFO semantics, interleaving correctness, and nullable support.
 */
class LinkedListQueueTest {

    /**
     * A new queue should start empty, and pop/peek should be safe no-ops.
     */
    @Test
    fun `new queue is empty and safe`() {
        val q = LinkedListQueue<Double>()

        assertTrue(q.isEmpty())
        assertNull(q.peek())
        assertNull(q.dequeue())
//        assertEquals(0, q.size)
//        assertEquals(emptyList<Double>(), q.toList())
    }

    /**
     * Enqueue and dequeue should follow FIFO (first in, first out) ordering.
     */
    @Test
    fun `queue enqueue dequeue obeys FIFO`() {
        val q = LinkedListQueue<Int>()

        q.enqueue(10); q.enqueue(20); q.enqueue(30)
//        assertEquals(listOf(10, 20, 30), q.toList())
        assertEquals(10, q.peek())
        assertEquals(10, q.dequeue())
        assertEquals(20, q.dequeue())
        assertEquals(30, q.dequeue())
        assertTrue(q.isEmpty())
        assertNull(q.dequeue())
    }

    /**
     * Interleaved enqueue and dequeue operations should preserve queue invariants
     * and maintain correct front element visibility.
     */
    @Test
    fun `queue interleaving works`() {
        val q = LinkedListQueue<String>()

        q.enqueue("alpha")
        q.enqueue("beta")
        assertEquals("alpha", q.dequeue())
        q.enqueue("gamma")
//        assertEquals(listOf("beta","gamma"), q.toList())
        assertEquals("beta", q.peek())
        assertEquals("beta", q.dequeue())
        assertEquals("gamma", q.dequeue())
        assertTrue(q.isEmpty())
    }

    /**
     * Queues can store nullable values, but returning `null` makes it
     * ambiguous whether the queue was empty or contained a null element.
     */
    @Test
    fun `queue supports nullable elements but return null is ambiguous`() {
        val q = LinkedListQueue<String?>()

        q.enqueue(null)
        assertFalse(q.isEmpty())
        assertNull(q.peek())
        assertNull(q.dequeue())
        assertTrue(q.isEmpty())
    }
}