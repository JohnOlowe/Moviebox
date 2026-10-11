package com.transsnet.downloader.manager;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$layout;
import jg.c;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ti.b;

/* compiled from: source */
public final class u {

    /* renamed from: c  reason: collision with root package name */
    public static final a f71505c = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private boolean f71506a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f71507b;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public u() {
        this.f71506a = true;
        this.f71506a = b.f63654a.c();
    }

    private final View c(Context context) {
        View inflate = LayoutInflater.from(context).inflate(R$layout.layout_downloading_play_guide, (ViewGroup) null);
        Intrinsics.g(inflate, "inflate(...)");
        return inflate;
    }

    private final void e(FrameLayout frameLayout, View view) {
        int a11 = a0.a(106.0f);
        int a12 = a0.a(16.0f);
        Context context = view.getContext();
        Intrinsics.f(context, "null cannot be cast to non-null type android.app.Activity");
        View c11 = c((Activity) context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(a0.a(230.0f), -2);
        layoutParams.topMargin = a11;
        layoutParams.setMarginStart(a12);
        frameLayout.addView(c11, layoutParams);
        c11.postDelayed(new s(c11), 3000);
        c11.setOnClickListener(new t(c11));
        this.f71506a = false;
        b.f63654a.d();
    }

    /* access modifiers changed from: private */
    public static final void f(View view) {
        if (view.getParent() != null) {
            ViewParent parent = view.getParent();
            Intrinsics.f(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).removeView(view);
        }
    }

    /* access modifiers changed from: private */
    public static final void g(View view, View view2) {
        if (view.getParent() != null) {
            ViewParent parent = view.getParent();
            Intrinsics.f(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).removeView(view);
        }
    }

    public final void d(FrameLayout frameLayout, BaseViewHolder baseViewHolder, long j11) {
        View viewOrNull;
        Intrinsics.h(frameLayout, "fragmentRootView");
        Intrinsics.h(baseViewHolder, "holder");
        if (this.f71506a && !this.f71507b && (viewOrNull = baseViewHolder.getViewOrNull(R$id.iv_cover)) != null && c.i(viewOrNull)) {
            this.f71507b = true;
            e(frameLayout, viewOrNull);
        }
    }
}
