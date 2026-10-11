/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.transsion.player.longvideo.R$layout;
import ho.g;
import kotlin.jvm.internal.Intrinsics;

public final class LongVodRewardInterceptView
extends ConstraintLayout {
    private g a;

    public LongVodRewardInterceptView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public LongVodRewardInterceptView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public LongVodRewardInterceptView(Context object, AttributeSet attributeSet, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        object = LayoutInflater.from(this.getContext());
        int n9 = R$layout.long_vod_layout_reward_intercept;
        this.a = object = g.a(((LayoutInflater)object).inflate(n9, (ViewGroup)this));
    }

    public final g getBind() {
        return this.a;
    }

    public final void setBind(g g9) {
        this.a = g9;
    }
}

