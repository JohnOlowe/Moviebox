/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl.server.service;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.transsion.transfer.androidasync.http.Headers;
import com.transsion.transfer.androidasync.http.server.b;
import com.transsion.transfer.androidasync.http.server.d;
import com.transsion.transfer.androidasync.http.server.q;
import com.transsion.transfer.impl.TaskState;
import com.transsion.transfer.impl.entity.FileData;
import com.transsion.transfer.impl.entity.FileData$a;
import com.transsion.transfer.impl.g;
import com.transsion.transfer.impl.i;
import com.transsion.transfer.impl.server.service.NotifyFileErrorService$a;
import com.transsion.transfer.impl.server.service.NotifyFileErrorService$onRequest$data$1;
import com.transsion.transfer.impl.server.service.e;
import cv.f;
import iv.c;
import iv.c$a;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class NotifyFileErrorService
implements q {
    public static final NotifyFileErrorService$a d;
    private static final String e;
    private final g a;
    private i b;
    private final Lazy c;

    static {
        Object object = new NotifyFileErrorService$a(null);
        d = object;
        object = NotifyFileErrorService.class.getName();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Transfer-");
        stringBuilder.append((String)object);
        e = stringBuilder.toString();
    }

    public NotifyFileErrorService(g object, i i8) {
        Intrinsics.h(object, "fileHandler");
        Intrinsics.h(i8, "listener");
        this.a = object;
        this.b = i8;
        object = new e();
        this.c = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ Gson a() {
        return NotifyFileErrorService.d();
    }

    private final Gson c() {
        return (Gson)this.c.getValue();
    }

    private static final Gson d() {
        Gson gson = new Gson();
        return gson;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(b object, d d9) {
        Exception exception2;
        Object object2;
        Object object3;
        int n8;
        Object object4;
        String string2;
        block10: {
            int n9;
            block9: {
                block8: {
                    string2 = "";
                    try {
                        object4 = iv.c.d;
                        n8 = 0;
                        object3 = null;
                        object2 = object != null ? object.getHeaders() : null;
                        object2 = ((c$a)object4).c((Headers)object2);
                        Object object5 = ((Triple)object2).getFirst();
                        object5 = (String)object5;
                        object5 = ((Triple)object2).getSecond();
                        object5 = (Number)object5;
                        int n10 = ((Number)object5).intValue();
                        object2 = ((Triple)object2).getThird();
                        object2 = (String)object2;
                        int n11 = 1;
                        if (n10 < n11) {
                            if (d9 == null) return;
                            object = "protocol version compatible error";
                            n8 = -1;
                            object = ((c$a)object4).a(n8, (String)object, string2);
                            d9.send((String)object);
                            return;
                        }
                        if (object != null) {
                            object = object.D();
                            object = (f)object;
                            break block8;
                        }
                        object = null;
                    }
                    catch (Exception exception2) {}
                }
                n9 = object instanceof f;
                if (n9 == 0) {
                    object = null;
                }
                if (object == null) break block9;
                object3 = ((f)object).a();
                break block10;
            }
            object = this.c();
            object4 = new NotifyFileErrorService$onRequest$data$1();
            object4 = ((TypeToken)object4).getType();
            object = ((Gson)object).fromJson((String)object3, (Type)object4);
            object = (List)object;
            Intrinsics.e(object);
            object = (Iterable)object;
            object = object.iterator();
            while (true) {
                if ((n9 = object.hasNext()) == 0) {
                    object = iv.c.d;
                    object4 = "notify File Task change";
                    n8 = 0;
                    object3 = null;
                    object = ((c$a)object).a(0, (String)object4, string2);
                    object4 = new StringBuilder();
                    object3 = "createResponseJsonObj: ";
                    ((StringBuilder)object4).append((String)object3);
                    ((StringBuilder)object4).append((String)object);
                    if (d9 == null) return;
                    d9.send((String)object);
                    return;
                }
                object4 = object.next();
                object4 = (Pair)object4;
                i i8 = this.b;
                Object object6 = object3 = ((Pair)object4).getFirst();
                object6 = (String)object3;
                object3 = FileData.Companion;
                object4 = ((Pair)object4).getSecond();
                object4 = (Number)object4;
                n9 = ((Number)object4).intValue();
                TaskState taskState = ((FileData$a)object3).b(n9);
                long l8 = 0L;
                long l9 = 0L;
                i8.K((String)object2, (String)object6, taskState, l8, l9);
            }
        }
        if (d9 == null) return;
        object4 = iv.c.d;
        String string3 = exception2.getMessage();
        object3 = new StringBuilder();
        object2 = "server error:";
        ((StringBuilder)object3).append((String)object2);
        ((StringBuilder)object3).append(string3);
        string3 = ((StringBuilder)object3).toString();
        n8 = 500;
        string3 = ((c$a)object4).a(n8, string3, string2);
        d9.send(string3);
    }
}

