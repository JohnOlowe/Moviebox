/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.widget;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv_pugc.base.widget.BaseLoadMoreView;
import kotlin.jvm.internal.Intrinsics;

public final class UGCVideoDetailHorLoadMoreView
extends BaseLoadMoreView {
    public View getRootView(ViewGroup view) {
        Intrinsics.h(view, "parent");
        LayoutInflater layoutInflater = LayoutInflater.from(view.getContext());
        int n8 = R$layout.shorttv_view_ugc_video_item_load_more_hor;
        view = layoutInflater.inflate(n8, (ViewGroup)view, false);
        view.addOnAttachStateChangeListener(this);
        Intrinsics.e(view);
        return view;
    }
}

