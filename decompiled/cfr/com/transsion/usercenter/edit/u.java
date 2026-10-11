/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.edit;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import com.transsion.usercenter.edit.t;
import com.transsion.usercenter.edit.u$a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;

public final class u {
    public static final u$a b;
    private static final Lazy c;
    private Bitmap a;

    static {
        Object object;
        b = object = new u$a(null);
        object = LazyThreadSafetyMode.SYNCHRONIZED;
        t t8 = new t();
        c = LazyKt.a((LazyThreadSafetyMode)((Object)object), t8);
    }

    private u() {
    }

    public static /* synthetic */ u a() {
        return u.b();
    }

    private static final u b() {
        u u8 = new u();
        return u8;
    }

    public static final /* synthetic */ Lazy c() {
        return c;
    }

    public final Bitmap d() {
        return this.a;
    }

    public final void e(Bitmap bitmap2) {
        this.a = bitmap2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void f(Drawable drawable2) {
        Exception exception2;
        block3: {
            Bitmap.Config config;
            int n8;
            int n9;
            int n10;
            int n11;
            if (drawable2 == null) {
                return;
            }
            try {
                n11 = drawable2.getIntrinsicWidth();
                n10 = drawable2.getIntrinsicHeight();
                n9 = drawable2.getOpacity();
                n8 = -1;
                config = n9 != n8 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
            }
            catch (Exception exception2) {
                break block3;
            }
            Bitmap bitmap2 = Bitmap.createBitmap(n11, n10, config);
            Object object = "createBitmap(...)";
            Intrinsics.g(bitmap2, (String)object);
            object = new Canvas(bitmap2);
            n9 = drawable2.getIntrinsicWidth();
            n8 = drawable2.getIntrinsicHeight();
            drawable2.setBounds(0, 0, n9, n8);
            drawable2.draw((Canvas)object);
            this.a = bitmap2;
            return;
        }
        exception2.getMessage();
    }
}

