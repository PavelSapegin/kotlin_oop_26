package org.example.stack

import org.example.list.CustomArrayList
import org.example.list.CustomList

class ArrayListStack(
    private val inner: CustomArrayList = CustomArrayList(10))
    : Stack, CustomList by inner {


    override val isEmpty: Boolean
        get () = inner.size == 0

    override fun push(element: Int)
    {
        inner.add(element)
    }

    override fun pop() : Int {
        if (isEmpty) throw NoSuchElementException()
        return inner.removeAt(size-1)
    }

    override fun peek() : Int {
        if (isEmpty) throw NoSuchElementException()
        return inner[size-1]
    }

}