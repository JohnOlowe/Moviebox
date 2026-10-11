package com.transsion.shorttv_pugc.base.image.blurhash;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.util.LruCache;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;

/* compiled from: source */
public final class BlurHash {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public Context f65973a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public float f65974b;

    /* renamed from: c  reason: collision with root package name */
    private LruCache f65975c;

    /* renamed from: d  reason: collision with root package name */
    private final n0 f65976d = o0.a(y0.c());

    public BlurHash(Context context, int i11, float f11) {
        Intrinsics.h(context, "context");
        this.f65973a = context;
        this.f65974b = f11;
        this.f65975c = new LruCache(i11);
    }

    /* access modifiers changed from: private */
    public final void e(String str, BitmapDrawable bitmapDrawable) {
        this.f65975c.put(str, bitmapDrawable);
    }

    /* access modifiers changed from: private */
    public final BitmapDrawable g(String str) {
        return (BitmapDrawable) this.f65975c.get(str);
    }

    public final void f(String str, int i11, int i12, Function1 function1) {
        Intrinsics.h(str, "blurString");
        Intrinsics.h(function1, "response");
        t1 unused = k.d(this.f65976d, (CoroutineContext) null, (CoroutineStart) null, new BlurHash$execute$1(this, str, function1, i11, i12, (Continuation<? super BlurHash$execute$1>) null), 3, (Object) null);
    }
}
