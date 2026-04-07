import org.example.SingleLinkedList
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class SingleLinkedListTest {

    private lateinit var list: SingleLinkedList

    @BeforeEach
    fun setUp() {
        list = SingleLinkedList()
    }

    @Test
    fun `add elements`() {
        list.add(1)
        list.add(2)
        list.add(3)

        assertEquals(3, list.size)
        for (i in list.withIndex()) {
            assertEquals(i.index + 1, i.value)
        }
    }

    @Test
    fun `addFirst works correctly`() {
        list.add(2)
        list.addFirst(1)

        assertEquals(1, list[0])
        assertEquals(2, list[1])
    }

    @Test
    fun `remove element`() {
        list.add(1)
        list.add(2)
        list.add(3)

        assertTrue(list.remove(2))
        assertEquals(2, list.size)
        assertEquals(1, list[0])
        assertEquals(3, list[1])
    }

    @Test
    fun `remove non-existing element`() {
        list.add(1)
        list.add(2)

        val removed = list.remove(3)
        assertFalse(removed)
        assertEquals(2, list.size)
    }

    @Test
    fun `contains works`() {
        list.add(1)
        list.add(2)

        assertTrue(list.contains(1))
        assertFalse(list.contains(3))
    }

    @Test
    fun `get by index`() {
        list.add(10)
        list.add(20)
        list.add(30)

        assertEquals(10, list[0])
        assertEquals(20, list[1])
        assertEquals(30, list[2])
    }

    @Test
    fun `get throws exception on invalid index`() {
        list.add(10)
        list[0]

        assertThrows(IndexOutOfBoundsException::class.java) {
            list[5]
        }
    }

    @Test
    fun `indexOf works`() {
        list.add(10)
        list.add(20)
        list.add(30)

        assertEquals(1, list.indexOf(20))
    }

    @Test
    fun `set works`() {
        list.add(10)
        list.add(20)
        list.add(30)

        list[2] = 5
        assertEquals(5, list[2])
    }

    @Test
    fun `size of empty list is zero`() {
        assertEquals(0, list.size)
    }

    @Test
    fun `remove first element (head)`() {
        list.add(1)
        list.add(2)
        list.add(3)

        val result = list.remove(1)
        assertTrue(result)
        assertEquals(2, list.size)
        assertEquals(2, list[0]) // Теперь 2 — это голова
    }

    @Test
    fun `remove last element (tail)`() {
        list.add(1)
        list.add(2)
        val result = list.remove(2)
        assertTrue(result)
        assertEquals(1, list.size)
        assertThrows<IndexOutOfBoundsException> { list[1] }
    }

    @Test
    fun `remove from single element list`() {
        list.add(100)
        assertTrue(list.remove(100))
        assertEquals(0, list.size)
        assertNull(list.head)
    }

    @Test
    fun `get and set at the last index`() {
        list.add(1)
        list.add(2)
        list.add(3)

        val lastIdx = list.size - 1
        assertEquals(3, list[lastIdx])

        list[lastIdx] = 30
        assertEquals(30, list[lastIdx])
    }

    @Test
    fun `indexOf for non-existing and duplicate elements`() {
        list.add(10)
        list.add(20)
        list.add(10)

        assertEquals(0, list.indexOf(10)) // Должен вернуть ПЕРВОЕ вхождение
        assertEquals(1, list.indexOf(20))
        assertEquals(-1, list.indexOf(50))
    }

    @Test
    fun `iterator on empty list`() {
        val iterator = list.iterator()
        assertFalse(iterator.hasNext())
        assertThrows<IllegalStateException> { iterator.next() }
    }

    @Test
    fun `iterator manual traversal`() {
        list.add(1)
        list.add(2)
        val iterator = list.iterator()

        assertTrue(iterator.hasNext())
        assertEquals(1, iterator.next())
        assertTrue(iterator.hasNext())
        assertEquals(2, iterator.next())
        assertFalse(iterator.hasNext())
    }

    @Test
    fun `set throws exception on empty list or out of bounds`() {

        assertThrows<IndexOutOfBoundsException> {
            list[0] = 10
        }

        list.add(1)
        assertThrows<IndexOutOfBoundsException> {
            list[2] = 10
        }

        assertThrows<IndexOutOfBoundsException> {
            list[-1] = 10
        }
    }

}