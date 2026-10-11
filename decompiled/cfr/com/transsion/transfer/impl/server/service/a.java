/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl.server.service;

import android.text.TextUtils;
import com.transsion.transfer.androidasync.http.Headers;
import com.transsion.transfer.androidasync.http.Multimap;
import com.transsion.transfer.androidasync.http.server.MalformedRangeException;
import com.transsion.transfer.androidasync.http.server.b;
import com.transsion.transfer.androidasync.http.server.d;
import com.transsion.transfer.androidasync.http.server.q;
import com.transsion.transfer.impl.TaskState;
import com.transsion.transfer.impl.g;
import com.transsion.transfer.impl.i;
import com.transsion.transfer.impl.server.service.a$a;
import com.transsion.transfer.impl.server.service.a$b;
import iv.c;
import iv.c$a;
import java.io.File;
import java.util.Collection;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.text.Regex;

public final class a
implements q {
    public static final a$a c;
    private static final String d;
    private final g a;
    private i b;

    static {
        Object object = new a$a(null);
        c = object;
        object = a.class.getName();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Transfer-");
        stringBuilder.append((String)object);
        d = stringBuilder.toString();
    }

    public a(g g9, i i8) {
        Intrinsics.h(g9, "fileHandler");
        Intrinsics.h(i8, "listener");
        this.a = g9;
        this.b = i8;
    }

    public static final /* synthetic */ i a(a a9) {
        return a9.b;
    }

    public static final /* synthetic */ String c() {
        return d;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final long d(b object) {
        int n8;
        Object object2;
        if (object == null || (object = object.getHeaders()) == null || (object = ((Headers)object).c((String)(object2 = "Range"))) == null) {
            object = "";
        }
        int n9 = object.length();
        long l8 = 0L;
        if (n9 <= 0) return l8;
        object2 = new Regex("=");
        object = ((Regex)object2).split((CharSequence)object, 0);
        n9 = object.isEmpty() ? 1 : 0;
        int n10 = 1;
        if (n9 == 0) {
            n9 = object.size();
            object2 = object.listIterator(n9);
            while ((n8 = object2.hasPrevious()) != 0) {
                String string2 = (String)object2.previous();
                n8 = string2.length();
                if (n8 == 0) continue;
                object = (Iterable)object;
                n9 = object2.nextIndex() + n10;
                object = CollectionsKt.K0((Iterable)object, n9);
                break;
            }
        } else {
            object = CollectionsKt.l();
        }
        object = (Collection)object;
        object2 = new String[]{};
        object = object.toArray((T[])object2);
        n9 = ((Object)object).length;
        n8 = 2;
        if (n9 != n8) return l8;
        object2 = "bytes";
        Object object3 = object[0];
        n9 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n9 == 0) {
            return l8;
        }
        object = object[n10];
        object3 = "-";
        object2 = new Regex((String)object3);
        n9 = (object = ((Regex)object2).split((CharSequence)object, 0)).isEmpty() ? 1 : 0;
        if (n9 == 0) {
            int n11;
            n9 = object.size();
            object2 = object.listIterator(n9);
            while ((n11 = object2.hasPrevious()) != 0) {
                object3 = (String)object2.previous();
                n11 = object3.length();
                if (n11 == 0) continue;
                object = (Iterable)object;
                n9 = object2.nextIndex() + n10;
                object = CollectionsKt.K0((Iterable)object, n9);
                break;
            }
        } else {
            object = CollectionsKt.l();
        }
        object = (Collection)object;
        object2 = new String[]{};
        object = (String[])object.toArray((T[])object2);
        try {
            n9 = ((Object)object).length;
            if (n9 <= n8) {
                object2 = object[0];
                n9 = TextUtils.isEmpty((CharSequence)object2) ? 1 : 0;
                if (n9 != 0) return l8;
                object = object[0];
                return Long.parseLong((String)object);
            }
            object = new MalformedRangeException();
            throw object;
        }
        catch (Exception exception) {
            return l8;
        }
    }

    public void b(b b9, d d9) {
        Object object;
        int n8;
        Object object2;
        d d10 = d9;
        Ref$LongRef ref$LongRef = new Ref$LongRef();
        Object object3 = iv.c.d;
        boolean bl = false;
        Object object4 = null;
        if (b9 != null) {
            object2 = b9.getHeaders();
        } else {
            n8 = 0;
            object2 = null;
        }
        object2 = ((c$a)object3).c((Headers)object2);
        Object object5 = (String)((Triple)object2).getFirst();
        object5 = (Number)((Triple)object2).getSecond();
        int n9 = ((Number)object5).intValue();
        Object object6 = object2 = ((Triple)object2).getThird();
        object6 = (String)object2;
        n8 = 1;
        Object object7 = "";
        int n10 = -1;
        if (n9 < n8) {
            if (d10 != null) {
                object4 = "protocol version compatible error";
                object3 = ((c$a)object3).a(n10, (String)object4, object7);
                d10.send((String)object3);
            }
            return;
        }
        if (b9 != null && (object2 = b9.h()) != null && (object2 = ((Multimap)object2).getString((String)(object5 = "file"))) != null) {
            object5 = object2 = jv.a.a((String)object2);
        } else {
            n9 = 0;
            object5 = null;
        }
        if (object5 != null) {
            object4 = new File((String)object5);
        }
        Object object8 = object4;
        long l8 = this.d(b9);
        if (object4 != null) {
            long l9 = ((File)object4).length();
            object = l9;
        } else {
            int n11 = -1 >>> 1;
            object = n11;
        }
        long l10 = ((Number)object).longValue();
        object = new Ref$LongRef();
        ((Ref$LongRef)object).element = l8;
        if (object8 != null && (bl = ((File)object8).exists())) {
            if (d10 != null) {
                a$b a$b;
                object3 = a$b;
                object4 = this;
                object2 = object6;
                object7 = object;
                a$b = new a$b(this, (String)object6, (String)object5, (Ref$LongRef)object, l10, ref$LongRef);
                d10.n((File)object8, a$b);
            } else {
                object4 = this;
            }
        } else {
            object4 = this;
            if (object5 != null) {
                object8 = this.b;
                TaskState taskState = TaskState.NO_FILE;
                long l11 = 0L;
                Object object9 = object5;
                object8.K((String)object6, (String)object5, taskState, l11, l10);
            }
            object2 = new StringBuilder();
            object = "File not found,";
            ((StringBuilder)object2).append((String)object);
            ((StringBuilder)object2).append((String)object5);
            object2 = ((StringBuilder)object2).toString();
            object3 = ((c$a)object3).a(n10, (String)object2, object7);
            object2 = new StringBuilder();
            object5 = "createResponseJsonObj: ";
            ((StringBuilder)object2).append((String)object5);
            ((StringBuilder)object2).append((String)object3);
            if (d10 != null && (d10 = d10.c(n8 = 404)) != null) {
                d10.send((String)object3);
            }
        }
    }
}

