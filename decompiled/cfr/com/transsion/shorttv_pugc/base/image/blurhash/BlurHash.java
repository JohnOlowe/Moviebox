/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.image.blurhash;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.util.LruCache;
import com.transsion.shorttv_pugc.base.image.blurhash.BlurHash$execute$1;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;

public final class BlurHash {
    private Context a;
    private float b;
    private LruCache c;
    private final n0 d;

    public BlurHash(Context object, int n8, float f9) {
        Intrinsics.h(object, "context");
        this.a = object;
        this.b = f9;
        object = new LruCache(n8);
        this.c = object;
        this.d = object = o0.a(y0.c());
    }

    public static final /* synthetic */ void a(BlurHash blurHash, String string2, BitmapDrawable bitmapDrawable) {
        blurHash.e(string2, bitmapDrawable);
    }

    public static final /* synthetic */ BitmapDrawable b(BlurHash blurHash, String string2) {
        return blurHash.g(string2);
    }

    public static final /* synthetic */ Context c(BlurHash blurHash) {
        return blurHash.a;
    }

    public static final /* synthetic */ float d(BlurHash blurHash) {
        return blurHash.b;
    }

    private final void e(String string2, BitmapDrawable bitmapDrawable) {
        this.c.put(string2, bitmapDrawable);
    }

    private final BitmapDrawable g(String string2) {
        return (BitmapDrawable)this.c.get(string2);
    }

    public final void f(String string2, int n8, int n9, Function1 function1) {
        Intrinsics.h(string2, "blurString");
        Intrinsics.h(function1, "response");
        n0 n02 = this.d;
        BlurHash$execute$1 blurHash$execute$1 = new BlurHash$execute$1(this, string2, function1, n8, n9, null);
        i.d(n02, null, null, blurHash$execute$1, 3, null);
    }
}

