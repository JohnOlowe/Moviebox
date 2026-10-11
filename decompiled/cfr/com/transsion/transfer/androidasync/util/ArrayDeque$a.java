/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.util;

import com.transsion.transfer.androidasync.util.ArrayDeque;
import com.transsion.transfer.androidasync.util.b;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

class ArrayDeque$a
implements Iterator {
    private int a;
    private int b;
    private int c;
    final /* synthetic */ ArrayDeque d;

    private ArrayDeque$a(ArrayDeque arrayDeque) {
        int n8;
        int n9;
        this.d = arrayDeque;
        this.a = n9 = ArrayDeque.b(arrayDeque);
        this.b = n8 = ArrayDeque.c(arrayDeque);
        this.c = -1;
    }

    /* synthetic */ ArrayDeque$a(ArrayDeque arrayDeque, b b9) {
        this(arrayDeque);
    }

    public boolean hasNext() {
        int n8 = this.a;
        int n9 = this.b;
        n8 = n8 != n9 ? 1 : 0;
        return n8 != 0;
    }

    public Object next() {
        int n8 = this.a;
        int n9 = this.b;
        if (n8 != n9) {
            int n10;
            Object object = ArrayDeque.a(this.d);
            n9 = this.a;
            object = object[n9];
            ArrayDeque arrayDeque = this.d;
            n9 = ArrayDeque.c(arrayDeque);
            if (n9 == (n10 = this.b) && object != null) {
                n9 = this.a;
                this.c = n9++;
                n10 = ArrayDeque.a(this.d).length + -1;
                this.a = n9 &= n10;
                return object;
            }
            object = new ConcurrentModificationException();
            throw object;
        }
        NoSuchElementException noSuchElementException = new NoSuchElementException();
        throw noSuchElementException;
    }

    public void remove() {
        int n8 = this.c;
        if (n8 >= 0) {
            Object[] objectArray = this.d;
            if ((n8 = (int)(ArrayDeque.e((ArrayDeque)objectArray, n8) ? 1 : 0)) != 0) {
                n8 = this.a + -1;
                objectArray = ArrayDeque.a(this.d);
                int n9 = objectArray.length + -1;
                this.a = n8 &= n9;
                ArrayDeque arrayDeque = this.d;
                this.b = n8 = ArrayDeque.c(arrayDeque);
            }
            this.c = -1;
            return;
        }
        IllegalStateException illegalStateException = new IllegalStateException();
        throw illegalStateException;
    }
}

