/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.widget;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.transsion.shorttv.base.widget.BaseLoadMoreView;
import com.transsion.ugcvideodetail.R$layout;
import kotlin.jvm.internal.Intrinsics;

public final class UGCImmVideoLoadMoreView
extends BaseLoadMoreView {
    public View getRootView(ViewGroup view) {
        Intrinsics.h(view, "parent");
        LayoutInflater layoutInflater = LayoutInflater.from(view.getContext());
        int n8 = R$layout.view_ugc_imm_video_load_more;
        view = layoutInflater.inflate(n8, (ViewGroup)view, false);
        view.addOnAttachStateChangeListener(this);
        Intrinsics.e(view);
        return view;
    }
}

