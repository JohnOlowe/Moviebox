/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import android.text.TextUtils;
import bv.a;
import com.transsion.transfer.androidasync.AsyncServer;
import com.transsion.transfer.androidasync.http.Headers;
import com.transsion.transfer.androidasync.http.HttpUtil;
import com.transsion.transfer.androidasync.http.HttpUtil$EndEmitter;
import com.transsion.transfer.androidasync.http.Protocol;
import com.transsion.transfer.androidasync.http.g$c;
import com.transsion.transfer.androidasync.http.g$e;
import com.transsion.transfer.androidasync.http.j;
import com.transsion.transfer.androidasync.http.v;
import com.transsion.transfer.androidasync.p;
import com.transsion.transfer.androidasync.v$a;
import java.io.IOException;

class v$b
implements v$a {
    Headers a;
    String b;
    final /* synthetic */ g$c c;
    final /* synthetic */ v d;

    v$b(v object, g$c g$c) {
        this.d = object;
        this.c = g$c;
        this.a = object = new Headers();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(String object) {
        Exception exception2;
        block10: {
            int n8;
            Object object2;
            try {
                object = ((String)object).trim();
                object2 = this.b;
                if (object2 == null) {
                    this.b = object;
                    return;
                }
            }
            catch (Exception exception2) {
                break block10;
            }
            int n9 = TextUtils.isEmpty((CharSequence)object);
            if (n9 == 0) {
                object2 = this.a;
                ((Headers)object2).b((String)object);
                return;
            }
            object = this.b;
            object2 = " ";
            int n10 = 3;
            n9 = ((String[])(object = ((String)object).split((String)object2, n10))).length;
            if (n9 < (n8 = 2)) {
                String string2 = "Not HTTP";
                object2 = new IOException(string2);
                object = new Exception((Throwable)object2);
                throw object;
            }
            object2 = this.c;
            object2 = ((g$c)object2).g;
            Object object3 = this.a;
            object2.y((Headers)object3);
            n9 = 0;
            object2 = null;
            object3 = object[0];
            Object object4 = this.c;
            object4 = ((g$c)object4).g;
            object4.k((String)object3);
            object4 = this.c;
            object4 = ((g$c)object4).g;
            int n11 = 1;
            String string3 = object[n11];
            n11 = Integer.parseInt(string3);
            object4.c(n11);
            object4 = this.c;
            object4 = ((g$c)object4).g;
            n11 = ((String[])object).length;
            object = n11 == n10 ? object[n8] : "";
            object4.u((String)object);
            object = this.c;
            object = ((g$c)object).i;
            n10 = 0;
            Protocol protocol = null;
            object.g(null);
            object = this.c;
            object = ((g$c)object).g;
            object = object.socket();
            if (object == null) {
                return;
            }
            Object object5 = this.c;
            object5 = ((g$e)object5).b;
            n8 = ((j)object5).q() ? 1 : 0;
            if (n8 == 0) {
                object = object.a();
                object = HttpUtil$EndEmitter.P((AsyncServer)object, null);
            } else {
                object5 = this.c;
                object5 = ((g$c)object5).g;
                n8 = object5.b();
                if ((n8 = (int)(v.i(n8) ? 1 : 0)) != 0) {
                    object = object.a();
                    object = HttpUtil$EndEmitter.P((AsyncServer)object, null);
                } else {
                    protocol = Protocol.get((String)object3);
                    object5 = this.a;
                    object = HttpUtil.c((p)object, protocol, (Headers)object5, false);
                }
            }
            object2 = this.c;
            object2 = ((g$c)object2).g;
            object2.m((p)object);
            return;
        }
        a a9 = this.c.i;
        a9.g(exception2);
    }
}

