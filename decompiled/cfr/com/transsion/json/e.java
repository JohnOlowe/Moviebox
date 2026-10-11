/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.json;

import java.util.Iterator;
import java.util.Set;

public class e
implements Iterator {
    final Iterator[] a;
    int b = 0;

    public e(Set ... setArray) {
        int n8 = setArray.length;
        Iterator[] iteratorArray = new Iterator[n8];
        this.a = iteratorArray;
        for (int i8 = 0; i8 < (n8 = setArray.length); ++i8) {
            Iterator iterator;
            iteratorArray = this.a;
            iteratorArray[i8] = iterator = setArray[i8].iterator();
        }
    }

    public boolean hasNext() {
        Object object = this.a;
        int n8 = this.b;
        object = object[n8];
        int n9 = object.hasNext();
        n8 = 1;
        if (n9 != 0) {
            return n8 != 0;
        }
        this.b = n9 = this.b + n8;
        Iterator[] iteratorArray = this.a;
        int n10 = iteratorArray.length;
        if (n9 >= n10 || (n9 = (int)((object = iteratorArray[n9]).hasNext() ? 1 : 0)) == 0) {
            n8 = 0;
        }
        return n8 != 0;
    }

    public Object next() {
        Iterator[] iteratorArray = this.a;
        int n8 = this.b;
        return iteratorArray[n8].next();
    }

    public void remove() {
        Iterator[] iteratorArray = this.a;
        int n8 = this.b;
        iteratorArray[n8].remove();
    }
}

