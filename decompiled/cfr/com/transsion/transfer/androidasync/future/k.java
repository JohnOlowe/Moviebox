/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.future;

import com.transsion.transfer.androidasync.future.d;
import com.transsion.transfer.androidasync.future.l;
import com.transsion.transfer.androidasync.future.w;
import com.transsion.transfer.androidasync.future.z;
import java.util.Iterator;

public final class k
implements d {
    public final /* synthetic */ Iterator a;
    public final /* synthetic */ z b;
    public final /* synthetic */ w c;

    public /* synthetic */ k(Iterator iterator, z z8, w w8) {
        this.a = iterator;
        this.b = z8;
        this.c = w8;
    }

    public final void a(Exception exception) {
        Iterator iterator = this.a;
        z z8 = this.b;
        w w8 = this.c;
        l.a(iterator, z8, w8, exception);
    }
}

