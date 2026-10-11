/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.json;

import com.transsion.json.e;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

public class f
implements Set {
    final Set a;
    final Set b;

    public f(Set set) {
        this.a = set;
        this.b = set;
    }

    public Set a() {
        return this.a;
    }

    public boolean add(Object object) {
        return this.b.add(object);
    }

    public boolean addAll(Collection collection) {
        return this.b.addAll(collection);
    }

    public void clear() {
        this.b.clear();
    }

    public boolean contains(Object object) {
        boolean bl;
        Set set = this.b;
        boolean bl2 = set.contains(object);
        if (!bl2 && !(bl = (set = this.a).contains(object))) {
            bl = false;
            object = null;
        } else {
            bl = true;
        }
        return bl;
    }

    public boolean containsAll(Collection collection) {
        boolean bl;
        Set set = this.b;
        boolean bl2 = set.containsAll(collection);
        if (!bl2 && !(bl = (set = this.a).containsAll(collection))) {
            bl = false;
            collection = null;
        } else {
            bl = true;
        }
        return bl;
    }

    public boolean isEmpty() {
        Set set = this.b;
        boolean bl = set.isEmpty();
        if (bl && (bl = (set = this.a).isEmpty())) {
            bl = true;
        } else {
            bl = false;
            set = null;
        }
        return bl;
    }

    public Iterator iterator() {
        Set set = this.b;
        Set set2 = this.a;
        Set[] setArray = new Set[]{set, set2};
        e e9 = new e(setArray);
        return e9;
    }

    public boolean remove(Object object) {
        return this.b.remove(object);
    }

    public boolean removeAll(Collection collection) {
        return this.b.removeAll(collection);
    }

    public boolean retainAll(Collection collection) {
        return this.b.retainAll(collection);
    }

    public int size() {
        int n8 = this.b.size();
        int n9 = this.a.size();
        return n8 + n9;
    }

    public Object[] toArray() {
        Object[] objectArray = this.b.toArray();
        Object[] objectArray2 = this.a.toArray();
        int n8 = objectArray.length;
        int n9 = objectArray2.length;
        Object[] objectArray3 = new Object[n8 + n9];
        n9 = objectArray.length;
        System.arraycopy(objectArray, 0, objectArray3, 0, n9);
        int n10 = objectArray.length;
        n9 = objectArray2.length;
        System.arraycopy(objectArray2, 0, objectArray3, n10, n9);
        return objectArray3;
    }

    public Object[] toArray(Object[] object) {
        object = new IllegalStateException("Not implemeneted");
        throw object;
    }
}

