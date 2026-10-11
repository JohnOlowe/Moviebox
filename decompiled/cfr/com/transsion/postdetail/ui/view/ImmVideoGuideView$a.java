/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.transsion.postdetail.ui.view.ImmVideoGuideView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ImmVideoGuideView$a {
    private ImmVideoGuideView$a() {
    }

    public /* synthetic */ ImmVideoGuideView$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final ImmVideoGuideView a(ViewGroup viewGroup) {
        Intrinsics.h(viewGroup, "parentView");
        Object object = viewGroup.getContext();
        Intrinsics.g(object, "getContext(...)");
        ImmVideoGuideView immVideoGuideView = new ImmVideoGuideView((Context)object);
        int n8 = -1;
        object = new ViewGroup.LayoutParams(n8, n8);
        viewGroup.addView((View)immVideoGuideView, (ViewGroup.LayoutParams)object);
        return immVideoGuideView;
    }
}

