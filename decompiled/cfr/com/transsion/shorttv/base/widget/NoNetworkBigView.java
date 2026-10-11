/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.base.widget;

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
import com.transsion.shorttv.base.widget.h;
import com.transsion.shorttv.base.widget.i;
import com.transsion.shorttv.base.widget.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ms.r0;
import yr.b;

public final class NoNetworkBigView
extends ConstraintLayout {
    private r0 a;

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
        this.a = object = r0.b(LayoutInflater.from(context), this);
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
                View view = ((r0)object).c;
                Intrinsics.g(view, string2);
                b.e(view);
                view = ((r0)object).g;
                Intrinsics.g(view, (String)object2);
                b.e(view);
            } else {
                View view = ((r0)object).c;
                Intrinsics.g(view, string2);
                b.b(view);
                view = ((r0)object).g;
                Intrinsics.g(view, (String)object2);
                b.b(view);
            }
            object = ((r0)object).c;
            object2 = new i(context);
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

    public static /* synthetic */ void h(Context context, View view) {
        NoNetworkBigView.l(context, view);
    }

    public static /* synthetic */ void i(Function0 function0, View view) {
        NoNetworkBigView.k(function0, view);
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
        if (object != null && (object = ((r0)object).b) != null) {
            j j8 = new j(function0);
            ((View)object).setOnClickListener(j8);
        }
    }

    public final void onBackClick() {
    }

    public final void retry(Function0 function0) {
        Intrinsics.h(function0, "retryListener");
        Object object = this.a;
        if (object != null && (object = ((r0)object).f) != null) {
            h h9 = new h(function0);
            ((View)object).setOnClickListener(h9);
        }
    }

    public final void setTopMargin(int n8) {
        Object object = this.a;
        Object object2 = null;
        int n9 = (object = object != null && (object = ((r0)object).d) != null ? ((View)object).getLayoutParams() : null) instanceof ConstraintLayout$b;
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
        if (object3 != null && (object3 = ((r0)object3).d) != null) {
            ((View)object3).setLayoutParams((ViewGroup.LayoutParams)object2);
        }
    }

    public final void showTitle(boolean bl, String string2) {
        Intrinsics.h(string2, "title");
        r0 r02 = this.a;
        if (r02 != null) {
            View view;
            String string3 = "tvTitle";
            String string4 = "ivBack";
            if (bl) {
                view = r02.c;
                Intrinsics.g(view, string4);
                b.e(view);
                view = r02.g;
                Intrinsics.g(view, string3);
                b.e(view);
            } else {
                view = r02.c;
                Intrinsics.g(view, string4);
                b.b(view);
                view = r02.g;
                Intrinsics.g(view, string3);
                b.b(view);
            }
            view = r02.g;
            ((TextView)view).setText(string2);
        }
    }
}

