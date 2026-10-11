/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import android.net.Uri;
import bv.a;
import bv.b;
import com.transsion.transfer.androidasync.a0;
import com.transsion.transfer.androidasync.http.g$a;
import com.transsion.transfer.androidasync.http.j;
import com.transsion.transfer.androidasync.http.n;
import com.transsion.transfer.androidasync.http.n$b$a;
import java.util.Locale;

class n$b
implements b {
    final /* synthetic */ b a;
    final /* synthetic */ boolean b;
    final /* synthetic */ g$a c;
    final /* synthetic */ Uri d;
    final /* synthetic */ int e;
    final /* synthetic */ n f;

    n$b(n n8, b b9, boolean bl, g$a g$a, Uri uri, int n9) {
        this.f = n8;
        this.a = b9;
        this.b = bl;
        this.c = g$a;
        this.d = uri;
        this.e = n9;
    }

    public void a(Exception object, com.transsion.transfer.androidasync.j j8) {
        if (object != null) {
            this.a.a((Exception)object, j8);
            return;
        }
        boolean bl = this.b;
        if (!bl) {
            n n8 = this.f;
            g$a g$a = this.c;
            Uri uri = this.d;
            int n9 = this.e;
            b b9 = this.a;
            com.transsion.transfer.androidasync.j j9 = j8;
            n8.E(j8, g$a, uri, n9, b9);
            return;
        }
        object = Locale.ENGLISH;
        Object object2 = this.d.getHost();
        Object object3 = this.e;
        String string2 = this.d.getHost();
        Object[] objectArray = new Object[]{object2, object3, string2};
        object = String.format((Locale)object, "CONNECT %s:%s HTTP/1.1\r\nHost: %s\r\n\r\n", objectArray);
        object2 = this.c.b;
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("Proxying: ");
        ((StringBuilder)object3).append((String)object);
        object3 = ((StringBuilder)object3).toString();
        ((j)object2).u((String)object3);
        object = ((String)object).getBytes();
        object2 = new n$b$a(this, j8);
        a0.h(j8, (byte[])object, (a)object2);
    }
}

