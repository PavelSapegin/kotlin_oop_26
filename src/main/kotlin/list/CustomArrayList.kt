package org.example.list

open class CustomArrayList(startSize: Int): CustomList {
    var inner = IntArray(startSize)
    override var size = 0

    override fun get(index:Int): Int
    {
        if ((index < 0) || (index >= size)) throw IndexOutOfBoundsException()
        return inner[index]
    }

    override fun set(index: Int, value: Int)
    {
        if ((index < 0) || (index >= size))
            throw IndexOutOfBoundsException()
        inner[index] = value
    }

    private fun ensureCapacity()
    {
        if (size == inner.size)
        {
            resize(if (inner.isEmpty()) 1 else inner.size * 2)
        }
    }

    override fun add(element: Int) {
        ensureCapacity()
        inner[size++] = element
    }

    private fun resize(newSize: Int) {
        inner = inner.copyOf(newSize)
        // should return new array list with newSize size
        // and first size elements copied from this
    }

    override fun addFirst(element:Int)
    {
        ensureCapacity()
        for (i in size downTo 1)
        {
            inner[i] = inner[i - 1]
        }

        inner[0] = element
        size++

    }

    open fun removeAt(index:Int) : Int
    {
        if ((index < 0) || (index >= size))
            throw IndexOutOfBoundsException()

        val removedElement = inner[index]

        for (i in index until size - 1)
        {
            inner[i] = inner[i + 1]
        }

        size--

        return removedElement
    }

    override fun remove(element:Int): Boolean
    {
        for (i in 0 until size) {
            if (inner[i] == element)
            {
                removeAt(i)
                return true
            }
        }

        return false
    }

    override fun indexOf(element: Int) : Int
    {
        for (i in 0 until size)
        {
            if (inner[i] == element)
            {
                return i
            }
        }

        return -1
    }

    override fun iterator(): Iterator<Int> = object : Iterator<Int> {
        private var index = 0
        override fun hasNext(): Boolean = index < size
        override fun next() : Int = if (hasNext()) inner[index++] else throw NoSuchElementException()
    }
    companion object {
        fun customArrayListOf(vararg items: Int) =
            items.fold(CustomArrayList(items.size)) { list, item ->
                list.also { it.add(item) }
            }
    }
}