/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import android.net.Uri;
import android.text.TextUtils;
import bv.b;
import com.transsion.transfer.androidasync.http.g$a;
import com.transsion.transfer.androidasync.http.n;
import com.transsion.transfer.androidasync.http.n$b;
import com.transsion.transfer.androidasync.http.n$b$a;
import com.transsion.transfer.androidasync.j;
import com.transsion.transfer.androidasync.v$a;
import java.io.IOException;

class n$b$a$a
implements v$a {
    String a;
    final /* synthetic */ n$b$a b;

    n$b$a$a(n$b$a a9) {
        this.b = a9;
    }

    public void a(String object) {
        this.b.b.c.b.u((String)object);
        Object object2 = this.a;
        Object object3 = null;
        if (object2 == null) {
            object = ((String)object).trim();
            this.a = object;
            object2 = "HTTP/1.\\d 2\\d\\d .*";
            boolean bl = ((String)object).matches((String)object2);
            if (!bl) {
                this.b.a.t(null);
                this.b.a.s(null);
                object = this.b.b.a;
                object3 = new StringBuilder();
                ((StringBuilder)object3).append("non 2xx status line: ");
                String string2 = this.a;
                ((StringBuilder)object3).append(string2);
                object3 = ((StringBuilder)object3).toString();
                object2 = new IOException((String)object3);
                object3 = this.b.a;
                object.a((Exception)object2, (j)object3);
            }
        } else {
            boolean bl = TextUtils.isEmpty((CharSequence)(object = ((String)object).trim()));
            if (bl) {
                this.b.a.t(null);
                this.b.a.s(null);
                object = this.b;
                object2 = ((n$b$a)object).b;
                object3 = ((n$b)object2).f;
                j j8 = ((n$b$a)object).a;
                g$a g$a = ((n$b)object2).c;
                Uri uri = ((n$b)object2).d;
                int n8 = ((n$b)object2).e;
                b b9 = ((n$b)object2).a;
                ((n)object3).E(j8, g$a, uri, n8, b9);
            }
        }
    }
}

