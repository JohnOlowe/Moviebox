/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.util;

import com.transsion.transfer.androidasync.util.ArrayDeque$a;
import com.transsion.transfer.androidasync.util.ArrayDeque$b;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Queue;

public class ArrayDeque
extends AbstractCollection
implements Queue,
Cloneable,
Serializable {
    private static final int MIN_INITIAL_CAPACITY = 8;
    private static final long serialVersionUID = 2340985798034038923L;
    private transient Object[] elements;
    private transient int head;
    private transient int tail;

    public ArrayDeque() {
        Object[] objectArray = new Object[16];
        this.elements = objectArray;
    }

    public ArrayDeque(int n8) {
        this.allocateElements(n8);
    }

    public ArrayDeque(Collection collection) {
        int n8 = collection.size();
        this.allocateElements(n8);
        this.addAll(collection);
    }

    static /* bridge */ /* synthetic */ Object[] a(ArrayDeque arrayDeque) {
        return arrayDeque.elements;
    }

    private void allocateElements(int n8) {
        int n9 = 8;
        if (n8 >= n9) {
            n9 = n8 >>> 1;
            n8 |= n9;
            n9 = n8 >>> 2;
            n8 |= n9;
            n9 = n8 >>> 4;
            n8 |= n9;
            n9 = n8 >>> 8;
            n8 |= n9;
            n9 = n8 >>> 16;
            if ((n9 = (n8 |= n9) + 1) < 0) {
                n9 >>>= 1;
            }
        }
        Object[] objectArray = new Object[n9];
        this.elements = objectArray;
    }

    static /* bridge */ /* synthetic */ int b(ArrayDeque arrayDeque) {
        return arrayDeque.head;
    }

    static /* bridge */ /* synthetic */ int c(ArrayDeque arrayDeque) {
        return arrayDeque.tail;
    }

    private void checkInvariants() {
    }

    private Object[] copyElements(Object[] objectArray) {
        int n8 = this.head;
        int n9 = this.tail;
        if (n8 < n9) {
            Object[] objectArray2 = this.elements;
            int n10 = this.size();
            System.arraycopy(objectArray2, n8, objectArray, 0, n10);
        } else if (n8 > n9) {
            Object[] objectArray3 = this.elements;
            int n11 = objectArray3.length - n8;
            System.arraycopy(objectArray3, n8, objectArray, 0, n11);
            Object[] objectArray4 = this.elements;
            n9 = this.tail;
            System.arraycopy(objectArray4, 0, objectArray, n11, n9);
        }
        return objectArray;
    }

    private boolean delete(int n8) {
        this.checkInvariants();
        Object[] objectArray = this.elements;
        int n9 = objectArray.length;
        int n10 = 1;
        int n11 = this.head;
        int n12 = this.tail;
        int n13 = n8 - n11 & (n9 -= n10);
        int n14 = n12 - n8 & n9;
        int n15 = n12 - n11 & n9;
        if (n13 < n15) {
            n15 = 0;
            if (n13 < n14) {
                if (n11 <= n8) {
                    n8 = n11 + 1;
                    System.arraycopy(objectArray, n11, objectArray, n8, n13);
                } else {
                    Object object;
                    System.arraycopy(objectArray, 0, objectArray, n10, n8);
                    objectArray[0] = object = objectArray[n9];
                    n8 = n11 + 1;
                    n12 = n9 - n11;
                    System.arraycopy(objectArray, n11, objectArray, n8, n12);
                }
                objectArray[n11] = null;
                this.head = n8 = n11 + n10 & n9;
                return false;
            }
            if (n8 < n12) {
                n9 = n8 + 1;
                System.arraycopy(objectArray, n9, objectArray, n8, n14);
                this.tail = n12 -= n10;
            } else {
                Object object;
                n11 = n8 + 1;
                n13 = n9 - n8;
                System.arraycopy(objectArray, n11, objectArray, n8, n13);
                objectArray[n9] = object = objectArray[0];
                System.arraycopy(objectArray, n10, objectArray, 0, n12);
                this.tail = n8 = (n12 -= n10) & n9;
            }
            return n10 != 0;
        }
        ConcurrentModificationException concurrentModificationException = new ConcurrentModificationException();
        throw concurrentModificationException;
    }

    private void doubleCapacity() {
        int n8 = this.head;
        Object[] objectArray = this.elements;
        int n9 = objectArray.length;
        int n10 = n9 - n8;
        int n11 = n9 << 1;
        if (n11 >= 0) {
            Object[] objectArray2 = new Object[n11];
            System.arraycopy(objectArray, n8, objectArray2, 0, n10);
            System.arraycopy(this.elements, 0, objectArray2, n10, n8);
            this.elements = objectArray2;
            this.head = 0;
            this.tail = n9;
            return;
        }
        IllegalStateException illegalStateException = new IllegalStateException("Sorry, deque too big");
        throw illegalStateException;
    }

    static /* bridge */ /* synthetic */ boolean e(ArrayDeque arrayDeque, int n8) {
        return arrayDeque.delete(n8);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        objectInputStream.defaultReadObject();
        int n8 = objectInputStream.readInt();
        this.allocateElements(n8);
        this.head = 0;
        this.tail = n8;
        for (int i8 = 0; i8 < n8; ++i8) {
            Object object;
            Object[] objectArray = this.elements;
            objectArray[i8] = object = objectInputStream.readObject();
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) {
        int n8;
        objectOutputStream.defaultWriteObject();
        int n9 = this.size();
        objectOutputStream.writeInt(n9);
        Object[] objectArray = this.elements;
        n9 = objectArray.length + -1;
        int n10 = this.head;
        while (n10 != (n8 = this.tail)) {
            Object object = this.elements[n10];
            objectOutputStream.writeObject(object);
            n10 = n10 + 1 & n9;
        }
    }

    public boolean add(Object object) {
        this.addLast(object);
        return true;
    }

    public void addFirst(Object object) {
        if (object != null) {
            Object[] objectArray = this.elements;
            int n8 = this.head + -1;
            int n9 = objectArray.length + -1;
            this.head = n8 &= n9;
            objectArray[n8] = object;
            int n10 = this.tail;
            if (n8 == n10) {
                this.doubleCapacity();
            }
            return;
        }
        object = new NullPointerException("e == null");
        throw object;
    }

    public void addLast(Object object) {
        if (object != null) {
            int n8;
            Object[] objectArray = this.elements;
            int n9 = this.tail;
            objectArray[n9] = object;
            this.tail = n8 = objectArray.length + -1 & ++n9;
            int n10 = this.head;
            if (n8 == n10) {
                this.doubleCapacity();
            }
            return;
        }
        object = new NullPointerException("e == null");
        throw object;
    }

    public void clear() {
        int n8 = this.head;
        int n9 = this.tail;
        if (n8 != n9) {
            this.tail = 0;
            this.head = 0;
            Object[] objectArray = this.elements;
            int n10 = objectArray.length + -1;
            do {
                Object[] objectArray2 = this.elements;
                objectArray2[n8] = null;
            } while ((n8 = n8 + 1 & n10) != n9);
        }
    }

    public ArrayDeque clone() {
        Object object;
        try {
            object = super.clone();
        }
        catch (CloneNotSupportedException cloneNotSupportedException) {
            object = new AssertionError();
            throw object;
        }
        object = (ArrayDeque)object;
        Object[] objectArray = this.elements;
        Object[] objectArray2 = ((ArrayDeque)object).elements;
        int n8 = objectArray.length;
        System.arraycopy(objectArray, 0, objectArray2, 0, n8);
        return object;
    }

    public boolean contains(Object object) {
        Object object2;
        if (object == null) {
            return false;
        }
        Object[] objectArray = this.elements;
        int n8 = objectArray.length;
        int n9 = 1;
        n8 -= n9;
        int n10 = this.head;
        while ((object2 = this.elements[n10]) != null) {
            boolean bl = object.equals(object2);
            if (bl) {
                return n9 != 0;
            }
            n10 = n10 + 1 & n8;
        }
        return false;
    }

    public Iterator descendingIterator() {
        ArrayDeque$b arrayDeque$b = new ArrayDeque$b(this, null);
        return arrayDeque$b;
    }

    public Object element() {
        return this.getFirst();
    }

    public Object getFirst() {
        Object object = this.elements;
        int n8 = this.head;
        if ((object = object[n8]) != null) {
            return object;
        }
        object = new NoSuchElementException();
        throw object;
    }

    public Object getLast() {
        Object object = this.elements;
        int n8 = this.tail + -1;
        int n9 = ((Object[])object).length + -1;
        if ((object = object[n8 &= n9]) != null) {
            return object;
        }
        object = new NoSuchElementException();
        throw object;
    }

    public boolean isEmpty() {
        int n8 = this.head;
        int n9 = this.tail;
        n8 = n8 == n9 ? 1 : 0;
        return n8 != 0;
    }

    public Iterator iterator() {
        ArrayDeque$a arrayDeque$a = new ArrayDeque$a(this, null);
        return arrayDeque$a;
    }

    public boolean offer(Object object) {
        return this.offerLast(object);
    }

    public boolean offerFirst(Object object) {
        this.addFirst(object);
        return true;
    }

    public boolean offerLast(Object object) {
        this.addLast(object);
        return true;
    }

    public Object peek() {
        return this.peekFirst();
    }

    public Object peekFirst() {
        Object[] objectArray = this.elements;
        int n8 = this.head;
        return objectArray[n8];
    }

    public Object peekLast() {
        Object[] objectArray = this.elements;
        int n8 = this.tail + -1;
        int n9 = objectArray.length + -1;
        return objectArray[n8 &= n9];
    }

    public Object poll() {
        return this.pollFirst();
    }

    public Object pollFirst() {
        Object[] objectArray = this.elements;
        int n8 = this.head;
        Object object = objectArray[n8];
        if (object == null) {
            return null;
        }
        objectArray[n8] = null;
        ++n8;
        int n9 = objectArray.length + -1;
        this.head = n8 &= n9;
        return object;
    }

    public Object pollLast() {
        int n8 = this.tail + -1;
        Object[] objectArray = this.elements;
        int n9 = objectArray.length + -1;
        Object object = objectArray[n8 &= n9];
        if (object == null) {
            return null;
        }
        objectArray[n8] = null;
        this.tail = n8;
        return object;
    }

    public Object pop() {
        return this.removeFirst();
    }

    public void push(Object object) {
        this.addFirst(object);
    }

    public Object remove() {
        return this.removeFirst();
    }

    public boolean remove(Object object) {
        return this.removeFirstOccurrence(object);
    }

    public Object removeFirst() {
        Object object = this.pollFirst();
        if (object != null) {
            return object;
        }
        object = new NoSuchElementException();
        throw object;
    }

    public boolean removeFirstOccurrence(Object object) {
        Object object2;
        if (object == null) {
            return false;
        }
        Object[] objectArray = this.elements;
        int n8 = objectArray.length;
        int n9 = 1;
        n8 -= n9;
        int n10 = this.head;
        while ((object2 = this.elements[n10]) != null) {
            boolean bl = object.equals(object2);
            if (bl) {
                this.delete(n10);
                return n9 != 0;
            }
            n10 = n10 + 1 & n8;
        }
        return false;
    }

    public Object removeLast() {
        Object object = this.pollLast();
        if (object != null) {
            return object;
        }
        object = new NoSuchElementException();
        throw object;
    }

    public boolean removeLastOccurrence(Object object) {
        Object object2;
        if (object == null) {
            return false;
        }
        Object[] objectArray = this.elements;
        int n8 = objectArray.length;
        int n9 = 1;
        n8 -= n9;
        int n10 = this.tail - n9;
        while ((object2 = this.elements[n10 &= n8]) != null) {
            boolean bl = object.equals(object2);
            if (bl) {
                this.delete(n10);
                return n9 != 0;
            }
            n10 += -1;
        }
        return false;
    }

    public int size() {
        int n8 = this.tail;
        int n9 = this.head;
        n8 -= n9;
        n9 = this.elements.length + -1;
        return n8 & n9;
    }

    public Object[] toArray() {
        Object[] objectArray = new Object[this.size()];
        return this.copyElements(objectArray);
    }

    public Object[] toArray(Object[] objectArray) {
        int n8 = objectArray.length;
        int n9 = this.size();
        if (n8 < n9) {
            objectArray = (Object[])Array.newInstance(objectArray.getClass().getComponentType(), n9);
        }
        this.copyElements(objectArray);
        n8 = objectArray.length;
        if (n8 > n9) {
            n8 = 0;
            objectArray[n9] = null;
        }
        return objectArray;
    }
}

