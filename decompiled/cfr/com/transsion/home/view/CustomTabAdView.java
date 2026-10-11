/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.view;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.blankj.utilcode.util.a0;
import com.tn.lib.widget.R$color;
import com.transsion.home.bean.HomeTabItem;
import com.transsion.home.bean.NameImage;
import com.transsion.home.view.a;
import com.transsion.home.view.b;
import com.transsion.home.view.c;
import ej.f;
import ej.f$a;
import ej.f$b;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import ti.q;

public final class CustomTabAdView
extends FrameLayout
implements j00.b {
    public static final int $stable = 8;
    private AppCompatTextView a;
    private int b;
    private int c;
    private final Lazy d;
    private final Lazy e;

    public CustomTabAdView(Context object) {
        int n8;
        Intrinsics.h(object, "context");
        super((Context)object);
        int n9 = R$color.text_01;
        this.b = n9 = androidx.core.content.b.getColor((Context)object, n9);
        n9 = R$color.text_02;
        this.c = n8 = androidx.core.content.b.getColor((Context)object, n9);
        object = new a();
        this.d = object = LazyKt.b((Function0)object);
        object = new b();
        this.e = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ int a() {
        return CustomTabAdView.e();
    }

    public static /* synthetic */ int b() {
        return CustomTabAdView.f();
    }

    public static /* synthetic */ Unit c(CustomTabAdView customTabAdView, AppCompatImageView appCompatImageView, HomeTabItem homeTabItem, boolean bl, boolean bl2, long l8) {
        return CustomTabAdView.h(customTabAdView, appCompatImageView, homeTabItem, bl, bl2, l8);
    }

    private final void d(HomeTabItem object, AppCompatImageView appCompatImageView) {
        int n8;
        if (object != null && (object = ((HomeTabItem)object).getNameImage()) != null && (object = ((NameImage)object).getWidth()) != null) {
            float f9 = ((Number)object).intValue();
            n8 = a0.a(f9);
        } else {
            n8 = -2;
            float f10 = 0.0f / 0.0f;
        }
        int n9 = a0.a(22.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(n8, n9);
        layoutParams.gravity = 17;
        layoutParams.bottomMargin = n8 = 20;
        layoutParams.topMargin = n8;
        this.removeAllViews();
        q.a.a(appCompatImageView);
        this.addView((View)appCompatImageView, layoutParams);
    }

    private static final int e() {
        return a0.a(12.0f);
    }

    private static final int f() {
        return a0.a(10.0f);
    }

    private final void g(HomeTabItem object) {
        AppCompatTextView appCompatTextView;
        this.removeAllViews();
        Context context = this.getContext();
        this.a = appCompatTextView = new AppCompatTextView(context);
        object = object != null ? ((HomeTabItem)object).getName() : null;
        appCompatTextView.setText((CharSequence)object);
        appCompatTextView.setTextSize(14.0f);
        int n8 = -2;
        object = new FrameLayout.LayoutParams(n8, n8);
        n8 = this.getMLeftPadding();
        int n9 = this.getMRightPadding();
        ((View)appCompatTextView).setPadding(n8, 0, n9, 0);
        n8 = 17;
        appCompatTextView.setGravity(n8);
        ((FrameLayout.LayoutParams)object).gravity = n8;
        this.addView((View)appCompatTextView, (ViewGroup.LayoutParams)object);
    }

    private final int getMLeftPadding() {
        return ((Number)this.d.getValue()).intValue();
    }

    private final int getMRightPadding() {
        return ((Number)this.e.getValue()).intValue();
    }

    private static final Unit h(CustomTabAdView customTabAdView, AppCompatImageView appCompatImageView, HomeTabItem homeTabItem, boolean bl, boolean bl2, long l8) {
        if (!bl) {
            customTabAdView.removeView(appCompatImageView);
            customTabAdView.g(homeTabItem);
        }
        return Unit.a;
    }

    public final void changeTextColor(int n8, int n9) {
        this.c = n8;
        this.b = n9;
    }

    public int getContentBottom() {
        return 0;
    }

    public int getContentLeft() {
        return 0;
    }

    public int getContentRight() {
        return 0;
    }

    public int getContentTop() {
        return 0;
    }

    public void onDeselected(int n8, int n9) {
        float f9;
        Object object = this.a;
        if (object != null) {
            n9 = this.c;
            ((TextView)object).setTextColor(n9);
        }
        if ((object = this.a) != null) {
            n9 = 1096810496;
            f9 = 14.0f;
            ((TextView)object).setTextSize(f9);
        }
        object = this.a;
        n9 = 0;
        f9 = 0.0f;
        if (object != null && (object = ((TextView)object).getPaint()) != null) {
            ((Paint)object).setFakeBoldText(false);
            Object object2 = this.getContext();
            String string2 = "getContext(...)";
            Intrinsics.g(object2, string2);
            object2 = jg.a.d((Context)object2);
            ((Paint)object).setTypeface((Typeface)object2);
        }
        if ((object = this.a) != null) {
            int n10 = this.getMLeftPadding();
            int n11 = this.getMRightPadding();
            ((View)object).setPadding(n10, 0, n11, 0);
        }
    }

    public void onEnter(int n8, int n9, float f9, boolean bl) {
        float f10;
        Object object = this.a;
        if (object != null) {
            n9 = this.b;
            ((TextView)object).setTextColor(n9);
        }
        if ((object = this.a) != null) {
            n9 = 1098907648;
            f10 = 16.0f;
            ((TextView)object).setTextSize(f10);
        }
        if ((object = this.a) != null && (object = ((TextView)object).getPaint()) != null) {
            n9 = 1;
            f10 = Float.MIN_VALUE;
            ((Paint)object).setFakeBoldText(n9 != 0);
            Typeface typeface = Typeface.DEFAULT_BOLD;
            ((Paint)object).setTypeface(typeface);
        }
    }

    public void onLeave(int n8, int n9, float f9, boolean bl) {
        float f10;
        Object object = this.a;
        if (object != null) {
            n9 = this.c;
            ((TextView)object).setTextColor(n9);
        }
        if ((object = this.a) != null) {
            n9 = 1098907648;
            f10 = 16.0f;
            ((TextView)object).setTextSize(f10);
        }
        if ((object = this.a) != null && (object = ((TextView)object).getPaint()) != null) {
            n9 = 0;
            f10 = 0.0f;
            ((Paint)object).setFakeBoldText(false);
            Typeface typeface = Typeface.DEFAULT;
            ((Paint)object).setTypeface(typeface);
        }
    }

    public void onSelected(int n8, int n9) {
        float f9;
        Object object = this.a;
        if (object != null) {
            n9 = this.b;
            ((TextView)object).setTextColor(n9);
        }
        if ((object = this.a) != null) {
            n9 = 1098907648;
            f9 = 16.0f;
            ((TextView)object).setTextSize(f9);
        }
        if ((object = this.a) != null && (object = ((TextView)object).getPaint()) != null) {
            n9 = 1;
            f9 = Float.MIN_VALUE;
            ((Paint)object).setFakeBoldText(n9 != 0);
            Object object2 = this.getContext();
            String string2 = "getContext(...)";
            Intrinsics.g(object2, string2);
            object2 = jg.a.a((Context)object2);
            ((Paint)object).setTypeface((Typeface)object2);
        }
        if ((object = this.a) != null) {
            n9 = this.getMLeftPadding() + -2;
            int n10 = this.getMRightPadding() + -2;
            ((View)object).setPadding(n9, 0, n10, 0);
        }
    }

    public final void setTextColor(int n8) {
        AppCompatTextView appCompatTextView = this.a;
        if (appCompatTextView != null) {
            appCompatTextView.setTextColor(n8);
        }
    }

    public final void showData(HomeTabItem object) {
        Object object2 = new StringBuilder();
        ((StringBuilder)object2).append("CustomTabAdView --> showData() --> homeTabItem = ");
        ((StringBuilder)object2).append(object);
        ((StringBuilder)object2).append(" ");
        Object object3 = this.getContext();
        object2 = new AppCompatImageView((Context)object3);
        this.d((HomeTabItem)object, (AppCompatImageView)object2);
        if (object != null && (object3 = ((HomeTabItem)object).getNameImage()) != null && (object3 = ((NameImage)object3).getUrl()) != null) {
            Object object4 = f.a;
            Context context = this.getContext();
            String string2 = "getContext(...)";
            Intrinsics.g(context, string2);
            object3 = ((f$a)object4).m(context).g((String)object3);
            int n8 = R$color.transparent;
            object3 = ((f$b)object3).i(n8);
            object4 = new c(this, (AppCompatImageView)object2, (HomeTabItem)object);
            object = ((f$b)object3).b((Function3)object4);
            ((f$b)object).d((ImageView)object2);
        }
    }
}

