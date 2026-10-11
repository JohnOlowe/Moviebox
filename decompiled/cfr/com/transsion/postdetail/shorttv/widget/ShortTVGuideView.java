/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.core.content.b;
import com.blankj.utilcode.util.a0;
import com.tn.lib.widget.R$color;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.shorttv.widget.ShortTVGuideView$a;
import com.transsion.postdetail.shorttv.widget.g;
import com.transsion.postdetail.shorttv.widget.h;
import kotlin.jvm.internal.Intrinsics;
import so.f0;

public final class ShortTVGuideView
extends ConstraintLayout {
    public static final ShortTVGuideView$a Companion;
    private final f0 a;

    static {
        ShortTVGuideView$a shortTVGuideView$a;
        Companion = shortTVGuideView$a = new ShortTVGuideView$a(null);
    }

    public ShortTVGuideView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public ShortTVGuideView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public ShortTVGuideView(Context object, AttributeSet object2, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2, n8);
        int n9 = R$layout.layout_post_short_tv_guide;
        View.inflate((Context)object, n9, this);
        object2 = f0.a(this);
        Intrinsics.g(object2, "bind(...)");
        this.a = object2;
        n9 = R$color.black_50;
        int n10 = b.getColor((Context)object, n9);
        this.setBackgroundColor(n10);
        object = new g(this);
        this.setOnClickListener((View.OnClickListener)object);
        this.setFocusableInTouchMode(true);
        this.requestFocus();
        object = new h(this);
        this.setOnKeyListener((View.OnKeyListener)object);
    }

    public static /* synthetic */ boolean h(ShortTVGuideView shortTVGuideView, View view, int n8, KeyEvent keyEvent) {
        return ShortTVGuideView.k(shortTVGuideView, view, n8, keyEvent);
    }

    public static /* synthetic */ void i(ShortTVGuideView shortTVGuideView, View view) {
        ShortTVGuideView.j(shortTVGuideView, view);
    }

    private static final void j(ShortTVGuideView shortTVGuideView, View view) {
        shortTVGuideView.removeGuide();
    }

    private static final boolean k(ShortTVGuideView shortTVGuideView, View view, int n8, KeyEvent keyEvent) {
        int n9 = 4;
        if (n8 == n9 && (n9 = keyEvent.getAction()) == (n8 = 1)) {
            shortTVGuideView.removeGuide();
        }
        return false;
    }

    public final void removeGuide() {
        ViewParent viewParent = this.getParent();
        if (viewParent != null) {
            viewParent = this.getParent();
            String string2 = "null cannot be cast to non-null type android.view.ViewGroup";
            Intrinsics.f(viewParent, string2);
            viewParent = (ViewGroup)viewParent;
            ((ViewGroup)viewParent).removeView(this);
        }
    }

    public final void setEp(String string2) {
        Intrinsics.h(string2, "epText");
        this.a.d.setText(string2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void setPage(boolean bl) {
        float f9;
        ViewGroup.LayoutParams layoutParams = this.a.e.getLayoutParams();
        String string2 = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams";
        Intrinsics.f(layoutParams, string2);
        layoutParams = (ConstraintLayout$b)layoutParams;
        if (bl) {
            int n8 = 1119092736;
            f9 = 90.0f;
        } else {
            int n9 = 1115684864;
            f9 = 64.0f;
        }
        int n10 = a0.a(f9);
        ((ViewGroup.MarginLayoutParams)layoutParams).bottomMargin = n10;
        this.a.e.setLayoutParams(layoutParams);
    }
}

