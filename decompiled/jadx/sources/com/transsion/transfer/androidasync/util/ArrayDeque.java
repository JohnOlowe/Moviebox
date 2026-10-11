package com.transsion.transfer.androidasync.util;

import java.io.IOException;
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

/* compiled from: source */
public class ArrayDeque<E> extends AbstractCollection<E> implements Queue, Cloneable, Serializable {
    private static final int MIN_INITIAL_CAPACITY = 8;
    private static final long serialVersionUID = 2340985798034038923L;
    /* access modifiers changed from: private */
    public transient Object[] elements;
    /* access modifiers changed from: private */
    public transient int head;
    /* access modifiers changed from: private */
    public transient int tail;

    /* compiled from: source */
    private class a implements Iterator {

        /* renamed from: a  reason: collision with root package name */
        private int f67689a;

        /* renamed from: b  reason: collision with root package name */
        private int f67690b;

        /* renamed from: c  reason: collision with root package name */
        private int f67691c;

        public boolean hasNext() {
            if (this.f67689a != this.f67690b) {
                return true;
            }
            return false;
        }

        public Object next() {
            if (this.f67689a != this.f67690b) {
                Object obj = ArrayDeque.this.elements[this.f67689a];
                if (ArrayDeque.this.tail != this.f67690b || obj == null) {
                    throw new ConcurrentModificationException();
                }
                int i11 = this.f67689a;
                this.f67691c = i11;
                this.f67689a = (i11 + 1) & (ArrayDeque.this.elements.length - 1);
                return obj;
            }
            throw new NoSuchElementException();
        }

        public void remove() {
            int i11 = this.f67691c;
            if (i11 >= 0) {
                if (ArrayDeque.this.delete(i11)) {
                    this.f67689a = (this.f67689a - 1) & (ArrayDeque.this.elements.length - 1);
                    this.f67690b = ArrayDeque.this.tail;
                }
                this.f67691c = -1;
                return;
            }
            throw new IllegalStateException();
        }

        private a() {
            this.f67689a = ArrayDeque.this.head;
            this.f67690b = ArrayDeque.this.tail;
            this.f67691c = -1;
        }
    }

    /* compiled from: source */
    private class b implements Iterator {

        /* renamed from: a  reason: collision with root package name */
        private int f67693a;

        /* renamed from: b  reason: collision with root package name */
        private int f67694b;

        /* renamed from: c  reason: collision with root package name */
        private int f67695c;

        public boolean hasNext() {
            if (this.f67693a != this.f67694b) {
                return true;
            }
            return false;
        }

        public Object next() {
            int i11 = this.f67693a;
            if (i11 != this.f67694b) {
                this.f67693a = (i11 - 1) & (ArrayDeque.this.elements.length - 1);
                Object obj = ArrayDeque.this.elements[this.f67693a];
                if (ArrayDeque.this.head != this.f67694b || obj == null) {
                    throw new ConcurrentModificationException();
                }
                this.f67695c = this.f67693a;
                return obj;
            }
            throw new NoSuchElementException();
        }

        public void remove() {
            int i11 = this.f67695c;
            if (i11 >= 0) {
                if (!ArrayDeque.this.delete(i11)) {
                    this.f67693a = (this.f67693a + 1) & (ArrayDeque.this.elements.length - 1);
                    this.f67694b = ArrayDeque.this.head;
                }
                this.f67695c = -1;
                return;
            }
            throw new IllegalStateException();
        }

        private b() {
            this.f67693a = ArrayDeque.this.tail;
            this.f67694b = ArrayDeque.this.head;
            this.f67695c = -1;
        }
    }

    public ArrayDeque() {
        this.elements = new Object[16];
    }

    private void allocateElements(int i11) {
        int i12 = 8;
        if (i11 >= 8) {
            int i13 = i11 | (i11 >>> 1);
            int i14 = i13 | (i13 >>> 2);
            int i15 = i14 | (i14 >>> 4);
            int i16 = i15 | (i15 >>> 8);
            i12 = (i16 | (i16 >>> 16)) + 1;
            if (i12 < 0) {
                i12 >>>= 1;
            }
        }
        this.elements = new Object[i12];
    }

    private <T> T[] copyElements(T[] tArr) {
        int i11 = this.head;
        int i12 = this.tail;
        if (i11 < i12) {
            System.arraycopy(this.elements, i11, tArr, 0, size());
        } else if (i11 > i12) {
            Object[] objArr = this.elements;
            int length = objArr.length - i11;
            System.arraycopy(objArr, i11, tArr, 0, length);
            System.arraycopy(this.elements, 0, tArr, length, this.tail);
        }
        return tArr;
    }

    /* access modifiers changed from: private */
    public boolean delete(int i11) {
        checkInvariants();
        Object[] objArr = this.elements;
        int length = objArr.length - 1;
        int i12 = this.head;
        int i13 = this.tail;
        int i14 = (i11 - i12) & length;
        int i15 = (i13 - i11) & length;
        if (i14 >= ((i13 - i12) & length)) {
            throw new ConcurrentModificationException();
        } else if (i14 < i15) {
            if (i12 <= i11) {
                System.arraycopy(objArr, i12, objArr, i12 + 1, i14);
            } else {
                System.arraycopy(objArr, 0, objArr, 1, i11);
                objArr[0] = objArr[length];
                System.arraycopy(objArr, i12, objArr, i12 + 1, length - i12);
            }
            objArr[i12] = null;
            this.head = (i12 + 1) & length;
            return false;
        } else {
            if (i11 < i13) {
                System.arraycopy(objArr, i11 + 1, objArr, i11, i15);
                this.tail = i13 - 1;
            } else {
                System.arraycopy(objArr, i11 + 1, objArr, i11, length - i11);
                objArr[length] = objArr[0];
                System.arraycopy(objArr, 1, objArr, 0, i13);
                this.tail = (i13 - 1) & length;
            }
            return true;
        }
    }

    private void doubleCapacity() {
        int i11 = this.head;
        Object[] objArr = this.elements;
        int length = objArr.length;
        int i12 = length - i11;
        int i13 = length << 1;
        if (i13 >= 0) {
            Object[] objArr2 = new Object[i13];
            System.arraycopy(objArr, i11, objArr2, 0, i12);
            System.arraycopy(this.elements, 0, objArr2, i12, i11);
            this.elements = objArr2;
            this.head = 0;
            this.tail = length;
            return;
        }
        throw new IllegalStateException("Sorry, deque too big");
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        int readInt = objectInputStream.readInt();
        allocateElements(readInt);
        this.head = 0;
        this.tail = readInt;
        for (int i11 = 0; i11 < readInt; i11++) {
            this.elements[i11] = objectInputStream.readObject();
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        int length = this.elements.length - 1;
        for (int i11 = this.head; i11 != this.tail; i11 = (i11 + 1) & length) {
            objectOutputStream.writeObject(this.elements[i11]);
        }
    }

    public boolean add(E e11) {
        addLast(e11);
        return true;
    }

    public void addFirst(E e11) {
        if (e11 != null) {
            Object[] objArr = this.elements;
            int length = (this.head - 1) & (objArr.length - 1);
            this.head = length;
            objArr[length] = e11;
            if (length == this.tail) {
                doubleCapacity();
                return;
            }
            return;
        }
        throw new NullPointerException("e == null");
    }

    public void addLast(E e11) {
        if (e11 != null) {
            Object[] objArr = this.elements;
            int i11 = this.tail;
            objArr[i11] = e11;
            int length = (objArr.length - 1) & (i11 + 1);
            this.tail = length;
            if (length == this.head) {
                doubleCapacity();
                return;
            }
            return;
        }
        throw new NullPointerException("e == null");
    }

    public void clear() {
        int i11 = this.head;
        int i12 = this.tail;
        if (i11 != i12) {
            this.tail = 0;
            this.head = 0;
            int length = this.elements.length - 1;
            do {
                this.elements[i11] = null;
                i11 = (i11 + 1) & length;
            } while (i11 != i12);
        }
    }

    public boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        int length = this.elements.length - 1;
        int i11 = this.head;
        while (true) {
            Object obj2 = this.elements[i11];
            if (obj2 == null) {
                return false;
            }
            if (obj.equals(obj2)) {
                return true;
            }
            i11 = (i11 + 1) & length;
        }
    }

    public Iterator<E> descendingIterator() {
        return new b();
    }

    public E element() {
        return getFirst();
    }

    public E getFirst() {
        E e11 = this.elements[this.head];
        if (e11 != null) {
            return e11;
        }
        throw new NoSuchElementException();
    }

    public E getLast() {
        E[] eArr = this.elements;
        E e11 = eArr[(this.tail - 1) & (eArr.length - 1)];
        if (e11 != null) {
            return e11;
        }
        throw new NoSuchElementException();
    }

    public boolean isEmpty() {
        if (this.head == this.tail) {
            return true;
        }
        return false;
    }

    public Iterator<E> iterator() {
        return new a();
    }

    public boolean offer(E e11) {
        return offerLast(e11);
    }

    public boolean offerFirst(E e11) {
        addFirst(e11);
        return true;
    }

    public boolean offerLast(E e11) {
        addLast(e11);
        return true;
    }

    public E peek() {
        return peekFirst();
    }

    public E peekFirst() {
        return this.elements[this.head];
    }

    public E peekLast() {
        E[] eArr = this.elements;
        return eArr[(this.tail - 1) & (eArr.length - 1)];
    }

    public E poll() {
        return pollFirst();
    }

    public E pollFirst() {
        int i11 = this.head;
        E[] eArr = this.elements;
        E e11 = eArr[i11];
        if (e11 == null) {
            return null;
        }
        eArr[i11] = null;
        this.head = (i11 + 1) & (eArr.length - 1);
        return e11;
    }

    public E pollLast() {
        E[] eArr = this.elements;
        int length = (this.tail - 1) & (eArr.length - 1);
        E e11 = eArr[length];
        if (e11 == null) {
            return null;
        }
        eArr[length] = null;
        this.tail = length;
        return e11;
    }

    public E pop() {
        return removeFirst();
    }

    public void push(E e11) {
        addFirst(e11);
    }

    public E remove() {
        return removeFirst();
    }

    public E removeFirst() {
        E pollFirst = pollFirst();
        if (pollFirst != null) {
            return pollFirst;
        }
        throw new NoSuchElementException();
    }

    public boolean removeFirstOccurrence(Object obj) {
        if (obj == null) {
            return false;
        }
        int length = this.elements.length - 1;
        int i11 = this.head;
        while (true) {
            Object obj2 = this.elements[i11];
            if (obj2 == null) {
                return false;
            }
            if (obj.equals(obj2)) {
                delete(i11);
                return true;
            }
            i11 = (i11 + 1) & length;
        }
    }

    public E removeLast() {
        E pollLast = pollLast();
        if (pollLast != null) {
            return pollLast;
        }
        throw new NoSuchElementException();
    }

    public boolean removeLastOccurrence(Object obj) {
        if (obj == null) {
            return false;
        }
        int length = this.elements.length - 1;
        int i11 = this.tail - 1;
        while (true) {
            int i12 = i11 & length;
            Object obj2 = this.elements[i12];
            if (obj2 == null) {
                return false;
            }
            if (obj.equals(obj2)) {
                delete(i12);
                return true;
            }
            i11 = i12 - 1;
        }
    }

    public int size() {
        return (this.tail - this.head) & (this.elements.length - 1);
    }

    public Object[] toArray() {
        return copyElements(new Object[size()]);
    }

    public ArrayDeque<E> clone() {
        try {
            ArrayDeque<E> arrayDeque = (ArrayDeque) super.clone();
            Object[] objArr = this.elements;
            System.arraycopy(objArr, 0, arrayDeque.elements, 0, objArr.length);
            return arrayDeque;
        } catch (CloneNotSupportedException unused) {
            throw new AssertionError();
        }
    }

    public boolean remove(Object obj) {
        return removeFirstOccurrence(obj);
    }

    public <T> T[] toArray(T[] tArr) {
        int size = size();
        if (tArr.length < size) {
            tArr = (Object[]) Array.newInstance(tArr.getClass().getComponentType(), size);
        }
        copyElements(tArr);
        if (tArr.length > size) {
            tArr[size] = null;
        }
        return tArr;
    }

    public ArrayDeque(int i11) {
        allocateElements(i11);
    }

    public ArrayDeque(Collection<? extends E> collection) {
        allocateElements(collection.size());
        addAll(collection);
    }

    private void checkInvariants() {
    }
}
