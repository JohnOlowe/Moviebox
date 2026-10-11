/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.base.image.blurhash;

import android.app.Application;
import com.blankj.utilcode.util.Utils;
import com.transsion.shorttv.base.image.blurhash.BlurHash;
import com.transsion.shorttv.base.image.blurhash.d;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class e {
    public static final e a;
    private static final Lazy b;

    static {
        Object object = new e();
        a = object;
        object = new d();
        b = LazyKt.b((Function0)object);
    }

    private e() {
    }

    public static /* synthetic */ BlurHash a() {
        return e.b();
    }

    private static final BlurHash b() {
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        BlurHash blurHash = new BlurHash(application, 10, 0.6f);
        return blurHash;
    }

    public static /* synthetic */ void d(e e9, String string2, int n8, int n9, Function1 function1, int n10, Object object) {
        int n11 = n10 & 2;
        int n12 = 20;
        if (n11 != 0) {
            n8 = n12;
        }
        if ((n10 &= 4) != 0) {
            n9 = n12;
        }
        e9.c(string2, n8, n9, function1);
    }

    private final BlurHash e() {
        return (BlurHash)b.getValue();
    }

    public final void c(String string2, int n8, int n9, Function1 function1) {
        Intrinsics.h(string2, "blurString");
        Intrinsics.h(function1, "response");
        this.e().f(string2, n8, n9, function1);
    }
}

