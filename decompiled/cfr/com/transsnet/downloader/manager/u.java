/*
 * Decompiled with CFR 0.152.
 */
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
import com.transsnet.downloader.manager.s;
import com.transsnet.downloader.manager.t;
import com.transsnet.downloader.manager.u$a;
import jg.c;
import kotlin.jvm.internal.Intrinsics;
import ti.b;

public final class u {
    public static final u$a c;
    private boolean a = true;
    private boolean b;

    static {
        u$a u$a;
        c = u$a = new u$a(null);
    }

    public u() {
        boolean bl;
        this.a = bl = ti.b.a.c();
    }

    public static /* synthetic */ void a(View view, View view2) {
        u.g(view, view2);
    }

    public static /* synthetic */ void b(View view) {
        u.f(view);
    }

    private final View c(Context object) {
        object = LayoutInflater.from((Context)object);
        int n8 = R$layout.layout_downloading_play_guide;
        object = ((LayoutInflater)object).inflate(n8, null);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    private final void e(FrameLayout object, View object2) {
        int n8 = a0.a(106.0f);
        int n9 = a0.a(16.0f);
        object2 = ((View)object2).getContext();
        Intrinsics.f(object2, "null cannot be cast to non-null type android.app.Activity");
        object2 = (Activity)object2;
        object2 = this.c((Context)object2);
        int n10 = a0.a(230.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(n10, -2);
        layoutParams.topMargin = n8;
        layoutParams.setMarginStart(n9);
        ((ViewGroup)object).addView((View)object2, layoutParams);
        object = new s((View)object2);
        ((View)object2).postDelayed((Runnable)object, 3000L);
        object = new t((View)object2);
        ((View)object2).setOnClickListener((View.OnClickListener)object);
        this.a = false;
        ti.b.a.d();
    }

    private static final void f(View view) {
        ViewParent viewParent = view.getParent();
        if (viewParent != null) {
            viewParent = view.getParent();
            String string2 = "null cannot be cast to non-null type android.view.ViewGroup";
            Intrinsics.f(viewParent, string2);
            viewParent = (ViewGroup)viewParent;
            ((ViewGroup)viewParent).removeView(view);
        }
    }

    private static final void g(View view, View object) {
        object = view.getParent();
        if (object != null) {
            object = view.getParent();
            String string2 = "null cannot be cast to non-null type android.view.ViewGroup";
            Intrinsics.f(object, string2);
            object = (ViewGroup)object;
            ((ViewGroup)object).removeView(view);
        }
    }

    public final void d(FrameLayout frameLayout, BaseViewHolder object, long l8) {
        Intrinsics.h(frameLayout, "fragmentRootView");
        String string2 = "holder";
        Intrinsics.h(object, string2);
        int n8 = this.a;
        if (n8 == 0) {
            return;
        }
        n8 = this.b;
        if (n8 != 0) {
            return;
        }
        n8 = R$id.iv_cover;
        if ((object = ((BaseViewHolder)object).getViewOrNull(n8)) == null) {
            return;
        }
        n8 = jg.c.i((View)object) ? 1 : 0;
        if (n8 == 0) {
            return;
        }
        this.b = true;
        this.e(frameLayout, (View)object);
    }
}

