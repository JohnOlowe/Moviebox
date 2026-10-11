/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.util;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.AppCompatTextView;
import com.transsion.postdetail.util.f;
import kotlin.jvm.internal.Intrinsics;

public final class PlayScaleModeToast$ToastTextView
extends AppCompatTextView {
    private long a;
    private final Runnable b;

    public PlayScaleModeToast$ToastTextView(Context object) {
        Intrinsics.h(object, "context");
        super((Context)object);
        this.a = 1000L;
        this.b = object = new f(this);
    }

    public static /* synthetic */ void b(PlayScaleModeToast$ToastTextView playScaleModeToast$ToastTextView) {
        PlayScaleModeToast$ToastTextView.c(playScaleModeToast$ToastTextView);
    }

    private static final void c(PlayScaleModeToast$ToastTextView playScaleModeToast$ToastTextView) {
        playScaleModeToast$ToastTextView.setVisibility(0);
        ViewParent viewParent = playScaleModeToast$ToastTextView.getParent();
        boolean bl = viewParent instanceof ViewGroup;
        if (bl) {
            viewParent = (ViewGroup)viewParent;
            ((ViewGroup)viewParent).removeView(playScaleModeToast$ToastTextView);
        }
    }

    public final long getDelayTime() {
        return this.a;
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable2 = this.b;
        this.removeCallbacks(runnable2);
    }

    public final void setDelayTime(long l8) {
        this.a = l8;
    }

    public final void toast(String object) {
        Intrinsics.h(object, "msg");
        this.setText((CharSequence)object);
        object = this.b;
        this.removeCallbacks((Runnable)object);
        this.setVisibility(0);
        object = this.b;
        long l8 = this.a;
        this.postDelayed((Runnable)object, l8);
    }
}

