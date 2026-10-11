package com.transsion.transfer.androidasync.util;

import java.util.Hashtable;

/* compiled from: source */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private Hashtable f67703a = new Hashtable();

    public Object a(String str) {
        return this.f67703a.get(str);
    }

    public void b(String str, Object obj) {
        this.f67703a.put(str, obj);
    }
}
