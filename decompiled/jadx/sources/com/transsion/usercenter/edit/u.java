package com.transsion.usercenter.edit;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class u {

    /* renamed from: b  reason: collision with root package name */
    public static final a f68862b = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public static final Lazy f68863c = LazyKt.a(LazyThreadSafetyMode.SYNCHRONIZED, new t());

    /* renamed from: a  reason: collision with root package name */
    private Bitmap f68864a;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final u a() {
            return (u) u.f68863c.getValue();
        }

        private a() {
        }
    }

    private u() {
    }

    /* access modifiers changed from: private */
    public static final u b() {
        return new u();
    }

    public final Bitmap d() {
        return this.f68864a;
    }

    public final void e(Bitmap bitmap) {
        this.f68864a = bitmap;
    }

    public final void f(Drawable drawable) {
        Bitmap.Config config;
        if (drawable != null) {
            try {
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (drawable.getOpacity() != -1) {
                    config = Bitmap.Config.ARGB_8888;
                } else {
                    config = Bitmap.Config.RGB_565;
                }
                Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, config);
                Intrinsics.g(createBitmap, "createBitmap(...)");
                Canvas canvas = new Canvas(createBitmap);
                drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                drawable.draw(canvas);
                this.f68864a = createBitmap;
            } catch (Exception e11) {
                e11.getMessage();
            }
        }
    }
}
