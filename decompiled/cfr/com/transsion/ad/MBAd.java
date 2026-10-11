/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad;

import androidx.compose.animation.core.j0;
import com.transsion.ad.MBAd$a;
import com.transsion.ad.MBAd$initAd$2;
import com.transsion.ad.MBAd$initNonAd$2;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.y0;
import oi.a;

public final class MBAd {
    public static final MBAd a;
    private static final AtomicReference b;

    static {
        AtomicReference<Object> atomicReference = new AtomicReference<Object>();
        a = atomicReference;
        b = atomicReference = new AtomicReference<Object>(null);
    }

    private MBAd() {
    }

    public static final /* synthetic */ AtomicReference a() {
        return b;
    }

    public static final /* synthetic */ String b(MBAd mBAd) {
        return mBAd.d();
    }

    private final String d() {
        String string2 = MBAd.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    public final MBAd$a c() {
        return (MBAd$a)b.get();
    }

    public final Object e(MBAd$a object, Continuation object2) {
        MBAd$initAd$2 mBAd$initAd$2;
        Object object3 = b;
        boolean bl = j0.a((AtomicReference)object3, null, object);
        if (!bl) {
            a a9 = oi.a.a;
            object = this.d();
            object2 = new StringBuilder();
            ((StringBuilder)object2).append((String)object);
            ((StringBuilder)object2).append(" --> initAd() --> \u5e7f\u544aSDK\uff0c\u5df2\u7ecf\u521d\u59cb\u5316");
            String string2 = ((StringBuilder)object2).toString();
            oi.a.c(a9, string2, 6, false, 4, null);
            return Unit.a;
        }
        object3 = y0.b();
        object = i.g((CoroutineContext)object3, mBAd$initAd$2 = new MBAd$initAd$2((MBAd$a)object, null), (Continuation)object2);
        if (object == (object2 = IntrinsicsKt.f())) {
            return object;
        }
        return Unit.a;
    }

    public final Object f(String object, Continuation object2) {
        MBAd$initNonAd$2 mBAd$initNonAd$2;
        i0 i02 = y0.b();
        object = i.g(i02, mBAd$initNonAd$2 = new MBAd$initNonAd$2((String)object, null), (Continuation)object2);
        if (object == (object2 = IntrinsicsKt.f())) {
            return object;
        }
        return Unit.a;
    }

    public final boolean g() {
        boolean bl;
        MBAd$a mBAd$a = this.c();
        if (mBAd$a != null) {
            bl = mBAd$a.l();
        } else {
            bl = false;
            mBAd$a = null;
        }
        return bl;
    }
}

