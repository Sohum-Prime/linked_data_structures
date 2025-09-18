package org.example

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

/**
 * Unit tests for the functions in [PracticeProblems.kt].
 *
 * Covers stack reversal, parentheses validation, copying,
 * and splicing operations including edge cases.
 */
class PracticeProblemsTest {

    /**
     * Ensures [reverseStack] properly flips the order of elements.
     */
    @Test
    fun `reverseStack reverses`() {
        val s = LinkedListStack<Int>()
        listOf(1,2,3,4,5).forEach { s.push(it) } // top=5
        reverseStack(s)
        // now top should be 1
        val out = mutableListOf<Int>()
        while (!s.isEmpty()) out += s.pop()!!
        assertEquals(listOf(1,2,3,4,5), out) // popped order after reverse
    }

    /**
     * Valid well-formed parenthesis strings should return true.
     */
    @Test
    fun `valid parentheses happy paths`() {
        assertTrue(isValidParentheses("()"))
        assertTrue(isValidParentheses("()[]{}"))
        assertTrue(isValidParentheses("([])"))
    }

    /**
     * Invalid or misordered strings should return false.
     */
    @Test
    fun `valid parentheses rejects`() {
        assertFalse(isValidParentheses("(]"))
        assertFalse(isValidParentheses("([)]"))
        assertFalse(isValidParentheses("]"))
    }

    /**
     * [copyStack] should produce a separate stack with identical contents,
     * leaving the original stack intact.
     */
    @Test
    fun `copyStack returns equal but not same instance and preserves original`() {
        val s = LinkedListStack<Int>()
        listOf(1,2,3).forEach { s.push(it) } // top=3
        val copy = copyStack(s)
        // pop both in tandem; both should produce 3,2,1
        val a = mutableListOf<Int>()
        val b = mutableListOf<Int>()
        while (!s.isEmpty()) a += s.pop()!!
        while (!copy.isEmpty()) b += copy.pop()!!
        assertEquals(listOf(3,2,1), a)
        assertEquals(listOf(3,2,1), b)
    }

    /**
     * [spliceStack] should return a middle slice and leave remaining elements behind.
     */
    @Test
    fun `spliceStack basic middle slice`() {
        val s = LinkedListStack<Int>()
        listOf(1,2,3,4,5).forEach { s.push(it) } // bottom=1, top=5
        val out = spliceStack(s, 1, 4)           // remove [2,3,4]
        // out should have bottom=2, top=4  -> popping yields 4,3,2
        val poppedOut = mutableListOf<Int>()
        while (!out.isEmpty()) poppedOut += out.pop()!!
        assertEquals(listOf(4,3,2), poppedOut)
        // s should contain [1,5] in original order -> popping yields 5,1
        val poppedS = mutableListOf<Int>()
        while (!s.isEmpty()) poppedS += s.pop()!!
        assertEquals(listOf(5,1), poppedS)
    }

    /**
     * [spliceStack] should handle edge cases like empty slices and index clamping.
     */
    @Test
    fun `spliceStack handles edges and no-ops`() {
        val s = LinkedListStack<Int>()
        listOf(10,20,30).forEach { s.push(it) } // bottom=10 top=30
        val out1 = spliceStack(s, 0, 0)         // empty slice
        assertTrue(out1.isEmpty())
        val out2 = spliceStack(s, -5, 2)        // clamp -> remove [10,20]
        val r2 = mutableListOf<Int>()
        while (!out2.isEmpty()) r2 += out2.pop()!!
        assertEquals(listOf(20,10), r2)         // popped top->bottom
        val remaining = mutableListOf<Int>()
        while (!s.isEmpty()) remaining += s.pop()!!
        assertEquals(listOf(30), remaining)
    }
}