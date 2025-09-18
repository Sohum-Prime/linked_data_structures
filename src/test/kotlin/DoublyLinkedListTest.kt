package org.example

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

/**
 * Unit tests for [DoublyLinkedList]. These tests assert basic behavior,
 * edge cases (empty pops, nullable elements), and invariants such as
 * correct head/tail updates and traversal order.
 */
class DoublyLinkedListTest {

    /**
     * Verifies a new list starts empty and that read/remove ops
     * are safe no-ops (returning null) on an empty structure.
     */
    @Test
    fun `new list is empty and safe to poke`() {
        val list = DoublyLinkedList<Int>()

        assertTrue(list.isEmpty())
        assertNull(list.peekFront())
        assertNull(list.peekBack())
        assertNull(list.popFront())
        assertNull(list.popBack())
        assertEquals(0, list.size)
        assertEquals(emptyList<Int>(), list.toList())
    }

    /**
     * Pushing to the front and popping from the front should be LIFO
     * relative to the front pointer.
     */
    @Test
    fun `pushFront then popFront maintains LIFO at front`() {
        val list = DoublyLinkedList<Int>()
        list.pushFront(1)
        list.pushFront(2)
        list.pushFront(3)

        assertEquals(listOf(3, 2, 1), list.toList())
        assertEquals(3, list.peekFront())
        assertEquals(1, list.peekBack())
        assertEquals(3, list.popFront())
        assertEquals(2, list.popFront())
        assertEquals(1, list.popFront())
        assertTrue(list.isEmpty())
    }

    /**
     * Pushing to the back and popping from the back should be LIFO
     * relative to the back pointer.
     */
    @Test
    fun `pushBack then popBack maintains LIFO at back`() {
        val list = DoublyLinkedList<Int>()
        list.pushBack(10)
        list.pushBack(20)
        list.pushBack(30)

        assertEquals(listOf(10, 20, 30), list.toList())
        assertEquals(10, list.peekFront())
        assertEquals(30, list.peekBack())
        assertEquals(30, list.popBack())
        assertEquals(20, list.popBack())
        assertEquals(10, list.popBack())
        assertTrue(list.isEmpty())
    }

    /**
     * Mixed front/back operations should maintain correct head/tail,
     * size updates, and consistent forward/reverse traversals.
     */
    @Test
    fun `mixed operations keep invariants and ends correct`() {
        val list = DoublyLinkedList<Int>()
        list.pushFront(2)
        list.pushBack(3)
        list.pushFront(1)

        assertEquals(listOf(1, 2, 3), list.toList())
        assertEquals(listOf(3, 2, 1), list.toReversedList())
        assertEquals(1, list.peekFront())
        assertEquals(3, list.peekBack())
        assertEquals(1, list.popFront())
        assertEquals(3, list.popBack())
        assertFalse(list.isEmpty())
        assertEquals(2, list.peekFront())
    }

    /**
     * Ensures the data structure is generic and works with non-primitive types,
     * using a simple String scenario.
     */
    @Test
    fun `works with generics (Strings)`() {
        val list = DoublyLinkedList<String>()
        list.pushBack("alpha")
        list.pushFront("zero")
        list.pushBack("beta")

        assertEquals(listOf("zero", "alpha", "beta"), list.toList())
        assertEquals("zero", list.popFront())
        assertEquals("beta", list.popBack())
        assertEquals("alpha", list.popFront())
        assertTrue(list.isEmpty())
    }

    /**
     * Nullable element support: pushing null is allowed and behaves
     * like any value; peeks/pops return null accordingly.
     */
    @Test
    fun `nullable element support is allowed but ambiguous`() {
        val list = DoublyLinkedList<Int?>()
        list.pushBack(null)

        assertFalse(list.isEmpty())
        assertNull(list.peekFront())
        assertNull(list.popFront())
        assertTrue(list.isEmpty())
    }

    /**
     * Repeated removals on an empty list should be harmless and return null.
     */
    @Test
    fun `repeated pops on empty are no-ops`() {
        val list = DoublyLinkedList<Double>()

        repeat(3) { assertNull(list.popFront()) }
        repeat(3) { assertNull(list.popBack()) }
        assertTrue(list.isEmpty())
    }
}