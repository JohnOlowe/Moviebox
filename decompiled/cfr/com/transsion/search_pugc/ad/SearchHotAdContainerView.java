/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.ad;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import rq.o;

public final class SearchHotAdContainerView
extends ConstraintLayout {
    private List a;
    private NativeWrapperAdView b;

    public SearchHotAdContainerView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public SearchHotAdContainerView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public SearchHotAdContainerView(Context context, AttributeSet attributeSet, int n8) {
        Intrinsics.h(context, "context");
        super(context, attributeSet, n8);
    }

    public /* synthetic */ SearchHotAdContainerView(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    private final void h() {
        String string2;
        Object object;
        this.removeAllViews();
        Object object2 = new ArrayList();
        this.a = object2;
        object2 = LayoutInflater.from(this.getContext());
        boolean bl = true;
        object2 = o.c((LayoutInflater)object2, this, bl);
        Intrinsics.g(object2, "inflate(...)");
        List list2 = this.a;
        if (list2 != null) {
            object = ((o)object2).c;
            string2 = "nativeAdView1";
            Intrinsics.g(object, string2);
            list2.add(object);
        }
        if ((list2 = this.a) != null) {
            object = ((o)object2).d;
            string2 = "nativeAdView2";
            Intrinsics.g(object, string2);
            list2.add(object);
        }
        if ((list2 = this.a) != null) {
            object2 = ((o)object2).e;
            object = "nativeAdView3";
            Intrinsics.g(object2, (String)object);
            list2.add(object2);
        }
    }

    private final void i() {
        this.removeAllViews();
        Object object = this.getContext();
        Intrinsics.g(object, "getContext(...)");
        int n8 = 2;
        Object object2 = new NativeWrapperAdView((Context)object, null, n8, null);
        int n9 = View.generateViewId();
        ((View)object2).setId(n9);
        this.b = object2;
        int n10 = -2;
        object2 = new ConstraintLayout$b(-1, n10);
        n9 = 0;
        ((ConstraintLayout$b)object2).t = 0;
        ((ConstraintLayout$b)object2).v = 0;
        ((ConstraintLayout$b)object2).i = 0;
        ((ConstraintLayout$b)object2).l = 0;
        object = this.b;
        if (object != null) {
            ((View)object).setLayoutParams((ViewGroup.LayoutParams)object2);
        }
        object2 = this.b;
        this.addView((View)object2);
    }

    public final void destroy() {
        Object object = this.getParent();
        boolean bl = object instanceof ViewGroup;
        object = bl ? (ViewGroup)object : null;
        if (object != null) {
            ((ViewGroup)object).removeView(this);
        }
        this.removeAllViews();
        object = this.a;
        if (object != null) {
            object.clear();
        }
        this.b = null;
    }

    public final List getHiNativeAdViews() {
        boolean bl;
        Collection collection = this.a;
        if (collection == null || (bl = collection.isEmpty())) {
            this.h();
        }
        return this.a;
    }

    public final NativeWrapperAdView getNativeWrapperAdView() {
        NativeWrapperAdView nativeWrapperAdView = this.b;
        if (nativeWrapperAdView == null) {
            this.i();
        }
        return this.b;
    }
}

