/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import com.transsion.transfer.androidasync.future.f;
import com.transsion.transfer.androidasync.future.z;
import com.transsion.transfer.androidasync.http.g$a;
import com.transsion.transfer.androidasync.http.t;
import java.net.InetAddress;

public final class r
implements z {
    public final /* synthetic */ t a;
    public final /* synthetic */ int b;
    public final /* synthetic */ g$a c;

    public /* synthetic */ r(t t8, int n8, g$a g$a) {
        this.a = t8;
        this.b = n8;
        this.c = g$a;
    }

    public final f then(Object object) {
        t t8 = this.a;
        int n8 = this.b;
        g$a g$a = this.c;
        object = (InetAddress)object;
        return t.j(t8, n8, g$a, (InetAddress)object);
    }
}

