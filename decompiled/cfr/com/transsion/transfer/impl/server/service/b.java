/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl.server.service;

import com.transsion.transfer.androidasync.http.Headers;
import com.transsion.transfer.androidasync.http.server.d;
import com.transsion.transfer.androidasync.http.server.q;
import com.transsion.transfer.impl.entity.FileData;
import com.transsion.transfer.impl.g;
import com.transsion.transfer.impl.i;
import com.transsion.transfer.impl.server.service.b$a;
import iv.c;
import iv.c$a;
import java.util.Iterator;
import java.util.List;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

public final class b
implements q {
    public static final b$a c;
    private static final String d;
    private final g a;
    private i b;

    static {
        Object object = new b$a(null);
        c = object;
        object = b.class.getName();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Transfer-");
        stringBuilder.append((String)object);
        d = stringBuilder.toString();
    }

    public b(g g9, i i8) {
        Intrinsics.h(g9, "fileHandler");
        Intrinsics.h(i8, "listener");
        this.a = g9;
        this.b = i8;
    }

    public static final /* synthetic */ String a() {
        return d;
    }

    public void b(com.transsion.transfer.androidasync.http.server.b object, d d9) {
        boolean bl;
        int n8;
        Object object2 = iv.c.d;
        if (object != null) {
            object = object.getHeaders();
        } else {
            n8 = 0;
            object = null;
        }
        object = ((c$a)object2).c((Headers)object);
        Iterator iterator = (String)((Triple)object).getFirst();
        iterator = (Number)((Triple)object).getSecond();
        int n9 = ((Number)((Object)iterator)).intValue();
        object = (String)((Triple)object).getThird();
        int n10 = 1;
        String string2 = "";
        if (n9 < n10) {
            if (d9 != null) {
                n8 = -1;
                iterator = "protocol version compatible error";
                object = ((c$a)object2).a(n8, (String)((Object)iterator), string2);
                d9.send((String)object);
            }
            return;
        }
        iterator = mv.b.a.d();
        n10 = 0;
        object2 = ((c$a)object2).a(0, string2, iterator);
        Object object3 = iterator;
        object3 = ((Iterable)((Object)iterator)).iterator();
        while (bl = object3.hasNext()) {
            string2 = ((FileData)object3.next()).getFileRemotePath();
            StringBuilder stringBuilder = new StringBuilder();
            String string3 = "onRequest: ";
            stringBuilder.append(string3);
            stringBuilder.append(string2);
        }
        object3 = new StringBuilder();
        string2 = "createResponseJsonObj: ";
        ((StringBuilder)object3).append(string2);
        ((StringBuilder)object3).append((String)object2);
        if (d9 != null) {
            d9.send((String)object2);
        }
        this.b.n((String)object, (List)((Object)iterator));
    }
}

