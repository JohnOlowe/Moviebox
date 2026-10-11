/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.utils;

import android.graphics.Bitmap;
import com.transsion.push.utils.m$c;
import com.transsion.push.utils.m$d;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

class m$a
implements m$c {
    final /* synthetic */ HashMap a;
    final /* synthetic */ AtomicInteger b;
    final /* synthetic */ m$d c;

    m$a(HashMap hashMap, AtomicInteger atomicInteger, m$d m$d) {
        this.a = hashMap;
        this.b = atomicInteger;
        this.c = m$d;
    }

    public void a(String object, Bitmap object2) {
        HashMap hashMap = this.a;
        hashMap.put(object, object2);
        object = this.b;
        int n8 = ((AtomicInteger)object).decrementAndGet();
        if (n8 == 0) {
            object = this.c;
            object2 = this.a;
            object.a((HashMap)object2);
        }
    }
}

