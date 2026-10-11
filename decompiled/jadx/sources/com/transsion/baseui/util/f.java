package com.transsion.baseui.util;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public abstract class f implements View.OnClickListener {

    /* renamed from: c  reason: collision with root package name */
    public static final a f52706c = new a((DefaultConstructorMarker) null);

    /* renamed from: d  reason: collision with root package name */
    public static final int f52707d = 8;

    /* renamed from: a  reason: collision with root package name */
    private int f52708a;

    /* renamed from: b  reason: collision with root package name */
    private final Handler f52709b = new Handler(Looper.getMainLooper());

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    protected f() {
    }

    /* access modifiers changed from: private */
    public static final void b(f fVar, View view) {
        int i11 = fVar.f52708a;
        if (i11 == 1) {
            fVar.d(view);
        } else if (i11 >= 2) {
            fVar.c(view);
        }
        fVar.f52709b.removeCallbacksAndMessages((Object) null);
        fVar.f52708a = 0;
    }

    public abstract void c(View view);

    public abstract void d(View view);

    public void onClick(View view) {
        Intrinsics.h(view, "v");
        int i11 = this.f52708a + 1;
        this.f52708a = i11;
        if (i11 <= 1) {
            this.f52709b.postDelayed(new e(this, view), 300);
        }
    }
}
