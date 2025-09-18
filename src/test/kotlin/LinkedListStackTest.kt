package org.example

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

/**
 * Unit tests for [LinkedListStack]. Verifies empty behavior,
 * LIFO semantics, and support for nullable elements.
 */
class LinkedListStackTest {

    /**
     * A new stack should start empty, with safe no-op pop/peek.
     */
    @Test
    fun `new stack is empty and safe`() {
        val s = LinkedListStack<Int>()

        assertTrue(s.isEmpty())
        assertNull(s.peek())
        assertNull(s.pop())
//        assertEquals(0, s.size())
//        assertEquals(emptyList<Int>(), s.toList())
    }

    /**
     * Pushing and then popping must follow LIFO ordering (last in, first out).
     */
    @Test
    fun `stack push pop obeys LIFO`() {
        val s = LinkedListStack<Int>()

        s.push(1); s.push(2); s.push(3)
//        assertEquals(listOf(3, 2, 1), s.toList())
        assertEquals(3, s.peek())
        assertEquals(3, s.pop())
        assertEquals(2, s.pop())
        assertEquals(1, s.pop())
        assertTrue(s.isEmpty())
        assertNull(s.pop())
    }

    /**
     * Mixed pushes and pops should maintain invariants like
     * correct size and valid top element.
     */
    @Test
    fun `stack mixed operations keep invariants`() {
        val s = LinkedListStack<String>()

        s.push("a")
        assertEquals("a", s.peek())
        s.push("b")
//        assertEquals(listOf("b","a"), s.toList())
        assertEquals("b", s.pop())
        assertEquals("a", s.peek())
        assertEquals("a", s.pop())
        assertTrue(s.isEmpty())
    }

    /**
     * Nullable elements are allowed in the stack; however,
     * popped `null` values are indistinguishable from empty returns.
     */
    @Test
    fun `stack supports nullable elements but return null is ambiguous`() {
        val s = LinkedListStack<Int?>()

        s.push(null)
        assertFalse(s.isEmpty())
        assertNull(s.peek())
        assertNull(s.pop())
        assertTrue(s.isEmpty())
    }
}