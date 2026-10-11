/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import bv.d;
import com.transsion.transfer.androidasync.ByteBufferList;
import com.transsion.transfer.androidasync.p;
import com.transsion.transfer.androidasync.w$a;
import com.transsion.transfer.androidasync.w$f;
import com.transsion.transfer.androidasync.w$g;
import com.transsion.transfer.androidasync.w$h;
import com.transsion.transfer.androidasync.w$i;
import com.transsion.transfer.androidasync.w$j;
import com.transsion.transfer.androidasync.w$k;
import com.transsion.transfer.androidasync.w$l;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.LinkedList;

public class w
implements d {
    static Hashtable n;
    private w$l a;
    private w$l b;
    private w$l c;
    private w$l d;
    private w$l e;
    private w$j f;
    private w$j g;
    private w$j h;
    p i;
    private LinkedList j;
    private ArrayList k;
    ByteOrder l;
    ByteBufferList m;

    static {
        Hashtable hashtable;
        n = hashtable = new Hashtable();
    }

    public w(p p8) {
        Object object = new w$a(this, 0);
        this.a = object;
        super(this, 1);
        this.b = object;
        super(this, 2);
        this.c = object;
        super(this, 4);
        this.d = object;
        super(this, 8);
        this.e = object;
        this.f = object = new w$f(this);
        this.g = object = new w$g(this);
        this.h = object = new w$h(this);
        object = new LinkedList();
        this.j = object;
        super();
        this.k = object;
        this.l = object = ByteOrder.BIG_ENDIAN;
        this.m = object = new ByteBufferList();
        this.i = p8;
        p8.t(this);
    }

    static /* bridge */ /* synthetic */ ArrayList a(w w8) {
        return w8.k;
    }

    public void F(p object, ByteBufferList byteBufferList) {
        int n8;
        int n9;
        Object object2 = this.m;
        byteBufferList.f((ByteBufferList)object2);
        while ((n9 = ((LinkedList)(object2 = this.j)).size()) > 0) {
            object2 = this.m;
            n9 = ((ByteBufferList)object2).C();
            Object object3 = (w$l)this.j.peek();
            int n10 = ((w$l)object3).a;
            if (n9 < n10) break;
            object2 = this.m;
            object3 = this.l;
            ((ByteBufferList)object2).u((ByteOrder)object3);
            object2 = (w$l)this.j.poll();
            object3 = this.m;
            if ((object2 = ((w$l)object2).a((p)object, (ByteBufferList)object3)) == null) continue;
            object3 = this.j;
            ((LinkedList)object3).addFirst(object2);
        }
        if ((n8 = ((LinkedList)(object = this.j)).size()) == 0) {
            object = this.m;
            ((ByteBufferList)object).f(byteBufferList);
        }
    }

    public w b(int n8, w$j w$j) {
        LinkedList linkedList = this.j;
        w$i w$i = new w$i(n8, w$j);
        linkedList.add(w$i);
        return this;
    }

    public w c(byte by, d d9) {
        LinkedList linkedList = this.j;
        w$k w$k = new w$k(by, d9);
        linkedList.add(w$k);
        return this;
    }
}

