/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import android.net.Uri;
import com.transsion.transfer.androidasync.future.g;
import com.transsion.transfer.androidasync.http.g$a;
import com.transsion.transfer.androidasync.http.t;
import com.transsion.transfer.androidasync.j;

public final class q
implements g {
    public final /* synthetic */ t a;
    public final /* synthetic */ g$a b;
    public final /* synthetic */ Uri c;
    public final /* synthetic */ int d;

    public /* synthetic */ q(t t8, g$a g$a, Uri uri, int n8) {
        this.a = t8;
        this.b = g$a;
        this.c = uri;
        this.d = n8;
    }

    public final void a(Exception exception, Object object) {
        t t8 = this.a;
        g$a g$a = this.b;
        Uri uri = this.c;
        int n8 = this.d;
        Object object2 = object;
        object2 = (j)object;
        t.i(t8, g$a, uri, n8, exception, (j)object2);
    }
}

