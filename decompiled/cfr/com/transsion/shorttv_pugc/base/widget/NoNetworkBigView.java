/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.widget;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import com.blankj.utilcode.util.NetworkUtils;
import com.transsion.shorttv.R$color;
import com.transsion.shorttv_pugc.base.widget.g;
import com.transsion.shorttv_pugc.base.widget.h;
import com.transsion.shorttv_pugc.base.widget.i;
import ct.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ms.k;

public final class NoNetworkBigView
extends ConstraintLayout {
    private k a;

    public NoNetworkBigView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public NoNetworkBigView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, false, 8, null);
    }

    public NoNetworkBigView(Context context, AttributeSet object, int n8, boolean bl) {
        String string2 = "context";
        Intrinsics.h(context, string2);
        super(context, (AttributeSet)object, n8);
        this.a = object = k.b(LayoutInflater.from(context), this);
        n8 = -1;
        object = new ConstraintLayout$b(n8, n8);
        this.setLayoutParams((ViewGroup.LayoutParams)object);
        int n9 = R$color.short_tv_bg_01;
        this.setBackgroundResource(n9);
        object = this.a;
        if (object != null) {
            Object object2 = "tvTitle";
            string2 = "ivBack";
            if (bl) {
                View view = ((k)object).c;
                Intrinsics.g(view, string2);
                b.d(view);
                view = ((k)object).g;
                Intrinsics.g(view, (String)object2);
                b.d(view);
            } else {
                View view = ((k)object).c;
                Intrinsics.g(view, string2);
                b.b(view);
                view = ((k)object).g;
                Intrinsics.g(view, (String)object2);
                b.b(view);
            }
            object = ((k)object).c;
            object2 = new h(context);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
    }

    public /* synthetic */ NoNetworkBigView(Context context, AttributeSet attributeSet, int n8, boolean bl, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n9 &= 8) != 0) {
            bl = true;
        }
        this(context, attributeSet, n8, bl);
    }

    public NoNetworkBigView(Context context, boolean bl) {
        Intrinsics.h(context, "context");
        this(context, null, 0, bl);
    }

    public static /* synthetic */ void h(Function0 function0, View view) {
        NoNetworkBigView.k(function0, view);
    }

    public static /* synthetic */ void i(Context context, View view) {
        NoNetworkBigView.l(context, view);
    }

    public static /* synthetic */ void j(Function0 function0, View view) {
        NoNetworkBigView.m(function0, view);
    }

    private static final void k(Function0 function0, View view) {
        NetworkUtils.v();
        function0.invoke();
    }

    private static final void l(Context context, View view) {
        boolean bl = context instanceof Activity;
        if (bl) {
            context = (Activity)context;
            ((Activity)context).onBackPressed();
        }
    }

    private static final void m(Function0 function0, View view) {
        function0.invoke();
    }

    public static /* synthetic */ void showTitle$default(NoNetworkBigView noNetworkBigView, boolean bl, String string2, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            string2 = "";
        }
        noNetworkBigView.showTitle(bl, string2);
    }

    public final void goToSetting(Function0 function0) {
        Intrinsics.h(function0, "setting");
        Object object = this.a;
        if (object != null && (object = ((k)object).b) != null) {
            i i8 = new i(function0);
            ((View)object).setOnClickListener(i8);
        }
    }

    public final void retry(Function0 function0) {
        Intrinsics.h(function0, "retryListener");
        Object object = this.a;
        if (object != null && (object = ((k)object).f) != null) {
            g g9 = new g(function0);
            ((View)object).setOnClickListener(g9);
        }
    }

    public final void setTopMargin(int n8) {
        Object object = this.a;
        Object object2 = null;
        int n9 = (object = object != null && (object = ((k)object).d) != null ? ((View)object).getLayoutParams() : null) instanceof ConstraintLayout$b;
        if (n9 != 0) {
            object2 = object;
            object2 = (ConstraintLayout$b)object;
        }
        if (object2 == null) {
            object = null;
            n9 = -1;
            object2 = new ConstraintLayout$b(0, n9);
        }
        ((ViewGroup.MarginLayoutParams)object2).topMargin = n8;
        Object object3 = this.a;
        if (object3 != null && (object3 = ((k)object3).d) != null) {
            ((View)object3).setLayoutParams((ViewGroup.LayoutParams)object2);
        }
    }

    public final void showTitle(boolean bl, String string2) {
        Intrinsics.h(string2, "title");
        k k8 = this.a;
        if (k8 != null) {
            View view;
            String string3 = "tvTitle";
            String string4 = "ivBack";
            if (bl) {
                view = k8.c;
                Intrinsics.g(view, string4);
                b.d(view);
                view = k8.g;
                Intrinsics.g(view, string3);
                b.d(view);
            } else {
                view = k8.c;
                Intrinsics.g(view, string4);
                b.b(view);
                view = k8.g;
                Intrinsics.g(view, string3);
                b.b(view);
            }
            view = k8.g;
            ((TextView)view).setText(string2);
        }
    }
}

