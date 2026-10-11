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
import com.transsion.transfer.impl.g;
import com.transsion.transfer.impl.i;
import com.transsion.transfer.impl.server.service.NotifyFileFinishService$a;
import com.transsion.transfer.impl.server.service.NotifyFileFinishService$onRequest$array$1;
import com.transsion.transfer.impl.server.service.f;
import iv.c;
import iv.c$a;
import java.io.File;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Triple;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class NotifyFileFinishService
implements q {
    public static final NotifyFileFinishService$a d;
    private static final String e;
    private final g a;
    private i b;
    private final Lazy c;

    static {
        Object object = new NotifyFileFinishService$a(null);
        d = object;
        object = NotifyFileFinishService.class.getName();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Transfer-");
        stringBuilder.append((String)object);
        e = stringBuilder.toString();
    }

    public NotifyFileFinishService(g object, i i8) {
        Intrinsics.h(object, "fileHandler");
        Intrinsics.h(i8, "listener");
        this.a = object;
        this.b = i8;
        object = new f();
        this.c = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ Gson a() {
        return NotifyFileFinishService.d();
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
            boolean bl;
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
                        int n9 = ((Number)object5).intValue();
                        object2 = ((Triple)object2).getThird();
                        object2 = (String)object2;
                        int n10 = 1;
                        if (n9 < n10) {
                            if (d9 == null) return;
                            object = "protocol version compatible error";
                            n8 = -1;
                            object = ((c$a)object4).a(n8, (String)object, string2);
                            d9.send((String)object);
                            return;
                        }
                        if (object != null) {
                            object = object.D();
                            object = (cv.f)object;
                            break block8;
                        }
                        object = null;
                    }
                    catch (Exception exception2) {}
                }
                bl = object instanceof cv.f;
                if (!bl) {
                    object = null;
                }
                if (object == null) break block9;
                object3 = ((cv.f)object).a();
                break block10;
            }
            object = this.c();
            object4 = new NotifyFileFinishService$onRequest$array$1();
            object4 = ((TypeToken)object4).getType();
            object = ((Gson)object).fromJson((String)object3, (Type)object4);
            if ((object = (List)object) != null) {
                object = (Iterable)object;
                object = object.iterator();
                while (bl = object.hasNext()) {
                    object4 = object.next();
                    object3 = new File((String)(object4 = (String)object4));
                    bl = ((File)object3).exists();
                    if (!bl) continue;
                    i i8 = this.b;
                    String string3 = ((File)object3).getAbsolutePath();
                    object4 = "getAbsolutePath(...)";
                    Intrinsics.g(string3, (String)object4);
                    TaskState taskState = TaskState.FINISH;
                    long l8 = ((File)object3).length();
                    long l9 = ((File)object3).length();
                    i8.K((String)object2, string3, taskState, l8, l9);
                }
            }
            object = iv.c.d;
            object4 = "noitfy server success";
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
        if (d9 == null) return;
        object4 = iv.c.d;
        String string4 = exception2.getMessage();
        object3 = new StringBuilder();
        object2 = "server error:";
        ((StringBuilder)object3).append((String)object2);
        ((StringBuilder)object3).append(string4);
        string4 = ((StringBuilder)object3).toString();
        n8 = 500;
        string4 = ((c$a)object4).a(n8, string4, string2);
        d9.send(string4);
    }
}

