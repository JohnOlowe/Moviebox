/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import com.blankj.utilcode.util.NetworkUtils;
import com.noober.background.view.BLTextView;
import com.transsion.postdetail.R$mipmap;
import com.transsion.postdetail.ui.view.s;
import com.transsion.postdetail.ui.view.t;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import so.r0;

public final class ImmVideoNoNetworkView
extends ConstraintLayout {
    private final r0 a;

    public ImmVideoNoNetworkView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public ImmVideoNoNetworkView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public ImmVideoNoNetworkView(Context object, AttributeSet attributeSet, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        object = r0.b(LayoutInflater.from((Context)object), this);
        Intrinsics.g(object, "inflate(...)");
        this.a = object;
        int n9 = -1;
        object = new ConstraintLayout$b(n9, n9);
        this.setLayoutParams((ViewGroup.LayoutParams)object);
        int n10 = R$mipmap.post_detail_local_video_bg;
        this.setBackgroundResource(n10);
    }

    public static /* synthetic */ void h(Function0 function0, View view) {
        ImmVideoNoNetworkView.k(function0, view);
    }

    public static /* synthetic */ void i(ImmVideoNoNetworkView immVideoNoNetworkView, Function0 function0, View view) {
        ImmVideoNoNetworkView.j(immVideoNoNetworkView, function0, view);
    }

    private static final void j(ImmVideoNoNetworkView object, Function0 function0, View view) {
        object = Result.Companion;
        NetworkUtils.v();
        object = Unit.a;
        try {
            Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            Object object2 = ResultKt.a(throwable);
            Result.constructor-impl(object2);
        }
        function0.invoke();
    }

    private static final void k(Function0 function0, View view) {
        function0.invoke();
    }

    public final void goToSetting(Function0 function0) {
        Intrinsics.h(function0, "setting");
        BLTextView bLTextView = this.a.b;
        s s8 = new s(this, function0);
        bLTextView.setOnClickListener(s8);
    }

    public final void retry(Function0 function0) {
        Intrinsics.h(function0, "retryListener");
        BLTextView bLTextView = this.a.d;
        t t8 = new t(function0);
        bLTextView.setOnClickListener(t8);
    }
}

