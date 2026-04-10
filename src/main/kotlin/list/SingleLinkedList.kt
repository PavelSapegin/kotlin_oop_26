package org.example.list

open class SingleLinkedList : CustomList {

    class Node
    {
        var value:Int = 0
        var next:Node? = null
    }

    var head:Node? = null

    override val size: Int
        get() {
            head?: return 0

            var curr = head
            var len:Int = 0
            while (curr != null)
            {
                len++
                curr = curr.next
            }
            return len
        }

    override fun add(element: Int) {
        if (head == null)
        {
            head = Node().also {it.value = element}
        }
        else
        {
            var curr:Node? = head
            while (curr?.next != null)
                curr = curr.next
            curr?.next = Node().also{it.value = element}
        }
    }

    override operator fun set(index: Int, value: Int) {
        if ((index >= size) || (index < 0))
            throw IndexOutOfBoundsException()

        var i:Int = 0
        var curr = head
        while (i != index && (curr?.next != null))
        {
            curr = curr.next
            i++
        }
        curr?.value = value
    }

    override fun addFirst(element: Int) {
        head = Node().also {
            it.value = element
            it.next = head
        }
    }

    override operator fun get(index: Int): Int {
        if ((index >= size) || (index < 0))
            throw IndexOutOfBoundsException()

        var curr:Node? = head
        var i = 0
        while ((i != index) && (curr?.next != null))
        {
            curr = curr.next
            i++
        }

        return curr?.value ?: throw NullPointerException()

    }

    override fun indexOf(element: Int): Int {

        var index: Int = 0
        for (i in this)
        {
            if (i == element)
                return index
            index++
        }

        return -1
    }

    override fun remove(element: Int): Boolean {
        var curr:Node? = head

        // check head
        if (curr?.value == element)
        {
            head = curr.next
            return true
        }

        var prev:Node? = null
        while (curr?.value != element && curr?.next != null)
        {
            prev = curr
            curr = curr.next
        }
        if (curr?.value == element)
        {
            prev?.next = curr.next
            return true
        }

        return false


    }

    open fun removeAt(index:Int) : Int
    {
        if ((index < 0) || (index >= size))
            throw IndexOutOfBoundsException()

        val removedElement: Int
        if (index == 0)
        {
            removedElement = head?.value ?: throw NullPointerException()
            head = head?.next
        }
        else
        {
            var prev = head

            for (i in 0 until index - 1) {
                prev = prev?.next
            }

            val target = prev?.next
            removedElement = target?.value ?: throw NullPointerException()

            prev?.next = target?.next
        }

        return removedElement
    }


    override fun iterator(): Iterator<Int> {
        return object : Iterator<Int> {
            var cur:Node? = head
            override fun hasNext(): Boolean {
                return cur != null
            }

            override fun next(): Int {
                val result:Int? = cur?.value
                cur = cur?.next
                return result ?: throw IllegalStateException()
            }
        }
    }

    companion object {
        fun singleLinkedListOf(vararg items: Int) =
            items.fold(SingleLinkedList()) { list, item ->
                list.also{ it.add(item) }
            }
    }
}