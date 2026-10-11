package com.transsion.json;

import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: source */
public class f implements Set {

    /* renamed from: a  reason: collision with root package name */
    final Set f55060a;

    /* renamed from: b  reason: collision with root package name */
    final Set f55061b = new HashSet();

    public f(Set set) {
        this.f55060a = set;
    }

    public Set a() {
        return this.f55060a;
    }

    public boolean add(Object obj) {
        return this.f55061b.add(obj);
    }

    public boolean addAll(Collection collection) {
        return this.f55061b.addAll(collection);
    }

    public void clear() {
        this.f55061b.clear();
    }

    public boolean contains(Object obj) {
        if (this.f55061b.contains(obj) || this.f55060a.contains(obj)) {
            return true;
        }
        return false;
    }

    public boolean containsAll(Collection collection) {
        if (this.f55061b.containsAll(collection) || this.f55060a.containsAll(collection)) {
            return true;
        }
        return false;
    }

    public boolean isEmpty() {
        if (!this.f55061b.isEmpty() || !this.f55060a.isEmpty()) {
            return false;
        }
        return true;
    }

    public Iterator iterator() {
        return new e(this.f55061b, this.f55060a);
    }

    public boolean remove(Object obj) {
        return this.f55061b.remove(obj);
    }

    public boolean removeAll(Collection collection) {
        return this.f55061b.removeAll(collection);
    }

    public boolean retainAll(Collection collection) {
        return this.f55061b.retainAll(collection);
    }

    public int size() {
        return this.f55061b.size() + this.f55060a.size();
    }

    public Object[] toArray() {
        Object[] array = this.f55061b.toArray();
        Object[] array2 = this.f55060a.toArray();
        Object[] objArr = new Object[(array.length + array2.length)];
        System.arraycopy(array, 0, objArr, 0, array.length);
        System.arraycopy(array2, 0, objArr, array.length, array2.length);
        return objArr;
    }

    public Object[] toArray(Object[] objArr) {
        throw new IllegalStateException("Not implemeneted");
    }
}
