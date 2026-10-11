/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.baseui.widget.BaseLoadMoreView;
import com.transsion.postdetail.R$layout;
import kotlin.jvm.internal.Intrinsics;

public final class ImmVideoLoadMoreView
extends BaseLoadMoreView {
    public View getLoadFailView(BaseViewHolder baseViewHolder) {
        Intrinsics.h(baseViewHolder, "holder");
        return super.getLoadFailView(baseViewHolder);
    }

    public View getRootView(ViewGroup view) {
        Intrinsics.h(view, "parent");
        LayoutInflater layoutInflater = LayoutInflater.from(view.getContext());
        int n8 = R$layout.view_video_item_load_more;
        view = layoutInflater.inflate(n8, (ViewGroup)view, false);
        view.addOnAttachStateChangeListener(this);
        Intrinsics.e(view);
        return view;
    }
}

