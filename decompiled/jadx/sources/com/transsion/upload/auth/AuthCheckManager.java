package com.transsion.upload.auth;

import com.transsion.upload.bean.TstTokenEntity;
import ew.a;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;

/* compiled from: source */
public final class AuthCheckManager {

    /* renamed from: a  reason: collision with root package name */
    public static final AuthCheckManager f68768a = new AuthCheckManager();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static TstTokenEntity f68769b;

    /* renamed from: c  reason: collision with root package name */
    private static final CopyOnWriteArrayList f68770c = new CopyOnWriteArrayList();

    /* renamed from: d  reason: collision with root package name */
    private static final AtomicBoolean f68771d = new AtomicBoolean(false);

    private AuthCheckManager() {
    }

    private final boolean e() {
        Object obj;
        long j11;
        boolean z10;
        Long expireTime;
        try {
            Result.Companion companion = Result.Companion;
            TstTokenEntity tstTokenEntity = f68769b;
            if (tstTokenEntity == null || (expireTime = tstTokenEntity.getExpireTime()) == null) {
                j11 = 0;
            } else {
                j11 = expireTime.longValue();
            }
            if (j11 - ((long) 60) > System.currentTimeMillis() / ((long) 1000)) {
                z10 = true;
            } else {
                z10 = false;
            }
            obj = Result.m1constructorimpl(Boolean.valueOf(z10));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        if (Result.m4exceptionOrNullimpl(obj) != null) {
            obj = Boolean.FALSE;
        }
        return ((Boolean) obj).booleanValue();
    }

    /* access modifiers changed from: private */
    public final String g() {
        String simpleName = AuthCheckManager.class.getSimpleName();
        Intrinsics.g(simpleName, "javaClass.simpleName");
        return simpleName;
    }

    private final boolean h(a aVar) {
        AtomicBoolean atomicBoolean = f68771d;
        if (atomicBoolean.get()) {
            f68770c.add(aVar);
            a aVar2 = a.f72997a;
            String g11 = g();
            aVar2.b(g11 + " --> 正在请求中...");
            return true;
        }
        atomicBoolean.set(true);
        return false;
    }

    /* access modifiers changed from: private */
    public final void i() {
        f68771d.set(false);
        for (a aVar : f68770c) {
            TstTokenEntity tstTokenEntity = f68769b;
            if (tstTokenEntity == null) {
                aVar.onFail("tstToken is empty");
            } else {
                aVar.a(tstTokenEntity);
            }
        }
        f68770c.clear();
        a aVar2 = a.f72997a;
        String g11 = g();
        aVar2.b(g11 + " --> notifyCallback() --> clear()");
    }

    private final void j(a aVar) {
        if (!h(aVar)) {
            t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new AuthCheckManager$requestAuth$1(aVar, (Continuation<? super AuthCheckManager$requestAuth$1>) null), 3, (Object) null);
        }
    }

    public final void f(a aVar) {
        if (!e()) {
            j(aVar);
        } else if (aVar != null) {
            aVar.a(f68769b);
        }
    }
}
