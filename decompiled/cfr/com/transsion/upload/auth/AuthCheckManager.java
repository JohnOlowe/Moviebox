/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.upload.auth;

import com.transsion.upload.auth.AuthCheckManager$requestAuth$1;
import com.transsion.upload.auth.a;
import com.transsion.upload.bean.TstTokenEntity;
import java.io.Serializable;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;

public final class AuthCheckManager {
    public static final AuthCheckManager a;
    private static TstTokenEntity b;
    private static final CopyOnWriteArrayList c;
    private static final AtomicBoolean d;

    static {
        Serializable serializable = new Serializable();
        a = serializable;
        c = serializable = new Serializable();
        serializable = new Serializable(false);
        d = serializable;
    }

    private AuthCheckManager() {
    }

    public static final /* synthetic */ String a(AuthCheckManager authCheckManager) {
        return authCheckManager.g();
    }

    public static final /* synthetic */ TstTokenEntity b() {
        return b;
    }

    public static final /* synthetic */ void c(AuthCheckManager authCheckManager) {
        authCheckManager.i();
    }

    public static final /* synthetic */ void d(TstTokenEntity tstTokenEntity) {
        b = tstTokenEntity;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final boolean e() {
        Object object;
        Object object2;
        block7: {
            Throwable throwable2;
            block6: {
                long l8;
                try {
                    object2 = Result.Companion;
                    object2 = b;
                    l8 = object2 != null && (object2 = ((TstTokenEntity)object2).getExpireTime()) != null ? (Long)object2 : 0L;
                }
                catch (Throwable throwable2) {
                    break block6;
                }
                int n8 = 60;
                long l9 = n8;
                l8 -= l9;
                {
                    l9 = System.currentTimeMillis();
                    int n9 = 1000;
                    long l10 = n9;
                    long l11 = l8 - (l9 /= l10);
                    long l12 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
                    if (l12 > 0) {
                        l12 = 1;
                    } else {
                        l12 = 0;
                        object2 = null;
                    }
                    object2 = (boolean)l12;
                    object2 = Result.constructor-impl(object2);
                    break block7;
                }
            }
            object = Result.Companion;
            object2 = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object = Result.exceptionOrNull-impl(object2);
        if (object == null) {
            return (Boolean)object2;
        }
        object2 = Boolean.FALSE;
        return (Boolean)object2;
    }

    private final String g() {
        String string2 = AuthCheckManager.class.getSimpleName();
        Intrinsics.g(string2, "javaClass.simpleName");
        return string2;
    }

    private final boolean h(a object) {
        Object object2 = d;
        boolean bl = ((AtomicBoolean)object2).get();
        boolean bl2 = true;
        if (bl) {
            c.add(object);
            object = ew.a.a;
            object2 = this.g();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object2);
            stringBuilder.append(" --> \u6b63\u5728\u8bf7\u6c42\u4e2d...");
            object2 = stringBuilder.toString();
            ((ew.a)object).b((String)object2);
            return bl2;
        }
        ((AtomicBoolean)object2).set(bl2);
        return false;
    }

    private final void i() {
        Object object;
        Object object2 = d;
        boolean bl = false;
        Object object3 = null;
        ((AtomicBoolean)object2).set(false);
        object2 = c.iterator();
        while (bl = object2.hasNext()) {
            object3 = (a)object2.next();
            object = b;
            if (object == null) {
                object = "tstToken is empty";
                object3.onFail((String)object);
                continue;
            }
            object3.a((TstTokenEntity)object);
        }
        c.clear();
        object2 = ew.a.a;
        object3 = this.g();
        object = new StringBuilder();
        ((StringBuilder)object).append((String)object3);
        ((StringBuilder)object).append(" --> notifyCallback() --> clear()");
        object3 = ((StringBuilder)object).toString();
        ((ew.a)object2).b((String)object3);
    }

    private final void j(a a9) {
        boolean bl = this.h(a9);
        if (bl) {
            return;
        }
        n0 n02 = o0.a(y0.b());
        AuthCheckManager$requestAuth$1 authCheckManager$requestAuth$1 = new AuthCheckManager$requestAuth$1(a9, null);
        i.d(n02, null, null, authCheckManager$requestAuth$1, 3, null);
    }

    public final void f(a a9) {
        boolean bl = this.e();
        if (bl) {
            if (a9 != null) {
                TstTokenEntity tstTokenEntity = b;
                a9.a(tstTokenEntity);
            }
        } else {
            this.j(a9);
        }
    }
}

