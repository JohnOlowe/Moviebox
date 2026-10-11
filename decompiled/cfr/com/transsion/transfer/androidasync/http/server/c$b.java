/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http.server;

import bv.a;
import bv.d;
import bv.d$a;
import com.transsion.transfer.androidasync.http.Headers;
import com.transsion.transfer.androidasync.http.HttpUtil;
import com.transsion.transfer.androidasync.http.Protocol;
import com.transsion.transfer.androidasync.http.server.c;
import com.transsion.transfer.androidasync.http.server.s;
import com.transsion.transfer.androidasync.p;
import com.transsion.transfer.androidasync.v$a;
import java.io.IOException;

class c$b
implements v$a {
    final /* synthetic */ c a;

    c$b(c c9) {
        this.a = c9;
    }

    public void a(String object) {
        Object object2 = c.Q(this.a);
        if (object2 == null) {
            c.R(this.a, (String)object);
            object = c.Q(this.a);
            object2 = "HTTP/";
            boolean bl = ((String)object).contains((CharSequence)object2);
            if (!bl) {
                this.a.W();
                object = this.a.i;
                object2 = new d$a();
                object.t((d)object2);
                object = this.a;
                String string2 = "data/header received was not not http";
                object2 = new IOException(string2);
                c.S((c)object, (Exception)object2);
            }
            return;
        }
        object2 = "\r";
        boolean bl = ((String)object2).equals(object);
        if (!bl) {
            c.O(this.a).b((String)object);
            return;
        }
        object = this.a;
        object2 = ((c)object).i;
        Object object3 = Protocol.HTTP_1_1;
        object = c.O((c)object);
        boolean bl2 = true;
        object = HttpUtil.c((p)object2, object3, (Headers)object, bl2);
        object2 = this.a;
        object3 = c.O((c)object2);
        object3 = ((c)object2).U((Headers)object3);
        ((c)object2).n = object3;
        object2 = this.a;
        object3 = ((c)object2).n;
        if (object3 == null) {
            object3 = c.P((c)object2);
            Object object4 = c.O(this.a);
            object3 = HttpUtil.b((p)object, (a)object3, (Headers)object4);
            ((c)object2).n = object3;
            object2 = this.a;
            object3 = ((c)object2).n;
            if (object3 == null) {
                object3 = c.O((c)object2);
                object3 = ((c)object2).X((Headers)object3);
                ((c)object2).n = object3;
                object2 = this.a;
                object3 = ((c)object2).n;
                if (object3 == null) {
                    object4 = c.O((c)object2);
                    String string3 = "Content-Type";
                    object4 = ((Headers)object4).c(string3);
                    object3 = new s((String)object4);
                    ((c)object2).n = object3;
                }
            }
        }
        object2 = this.a;
        object3 = ((c)object2).n;
        object2 = c.P((c)object2);
        object3.r((p)object, (a)object2);
        this.a.V();
    }
}

