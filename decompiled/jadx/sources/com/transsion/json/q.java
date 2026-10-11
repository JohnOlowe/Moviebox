package com.transsion.json;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* compiled from: source */
public class q {

    /* renamed from: a  reason: collision with root package name */
    final LinkedList f1925a = new LinkedList();

    public q a(String str) {
        this.f1925a.add(str);
        return this;
    }

    public List b() {
        return this.f1925a;
    }

    public int c() {
        return this.f1925a.size();
    }

    public String d() {
        return (String) this.f1925a.removeLast();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || q.class != obj.getClass()) {
            return false;
        }
        return this.f1925a.equals(((q) obj).f1925a);
    }

    public int hashCode() {
        return this.f1925a.hashCode();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("[ ");
        Iterator it = this.f1925a.iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            String str = (String) it.next();
            if (z10) {
                sb2.append(".");
            }
            sb2.append(str);
            z10 = true;
        }
        sb2.append(" ]");
        return sb2.toString();
    }
}
