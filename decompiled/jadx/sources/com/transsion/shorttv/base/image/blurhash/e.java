package com.transsion.shorttv.base.image.blurhash;

import android.app.Application;
import com.blankj.utilcode.util.Utils;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public static final e f64998a = new e();

    /* renamed from: b  reason: collision with root package name */
    private static final Lazy f64999b = LazyKt.b(new d());

    private e() {
    }

    /* access modifiers changed from: private */
    public static final BlurHash b() {
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return new BlurHash(a11, 10, 0.6f);
    }

    public static /* synthetic */ void d(e eVar, String str, int i11, int i12, Function1 function1, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 20;
        }
        if ((i13 & 4) != 0) {
            i12 = 20;
        }
        eVar.c(str, i11, i12, function1);
    }

    private final BlurHash e() {
        return (BlurHash) f64999b.getValue();
    }

    public final void c(String str, int i11, int i12, Function1 function1) {
        Intrinsics.h(str, "blurString");
        Intrinsics.h(function1, "response");
        e().f(str, i11, i12, function1);
    }
}
