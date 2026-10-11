package com.transsion.json;

import java.util.Iterator;
import java.util.Set;

/* compiled from: source */
public class e implements Iterator {

    /* renamed from: a  reason: collision with root package name */
    final Iterator[] f1887a;

    /* renamed from: b  reason: collision with root package name */
    int f1888b = 0;

    public e(Set... setArr) {
        this.f1887a = new Iterator[setArr.length];
        for (int i11 = 0; i11 < setArr.length; i11++) {
            this.f1887a[i11] = setArr[i11].iterator();
        }
    }

    public boolean hasNext() {
        if (this.f1887a[this.f1888b].hasNext()) {
            return true;
        }
        int i11 = this.f1888b + 1;
        this.f1888b = i11;
        Iterator[] itArr = this.f1887a;
        if (i11 >= itArr.length || !itArr[i11].hasNext()) {
            return false;
        }
        return true;
    }

    public Object next() {
        return this.f1887a[this.f1888b].next();
    }

    public void remove() {
        this.f1887a[this.f1888b].remove();
    }
}
