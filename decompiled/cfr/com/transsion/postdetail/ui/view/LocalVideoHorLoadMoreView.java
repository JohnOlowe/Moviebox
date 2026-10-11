/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.baseui.R$id;
import com.transsion.baseui.widget.BaseLoadMoreView;
import com.transsion.postdetail.R$layout;
import kotlin.jvm.internal.Intrinsics;

public final class LocalVideoHorLoadMoreView
extends BaseLoadMoreView {
    public View getLoadEndView(BaseViewHolder object) {
        Intrinsics.h(object, "holder");
        object = ((RecyclerView$b0)object).itemView;
        int n8 = R$id.tv_no_more;
        object = ((View)object).findViewById(n8);
        Intrinsics.g(object, "findViewById(...)");
        return object;
    }

    public View getRootView(ViewGroup view) {
        Intrinsics.h(view, "parent");
        LayoutInflater layoutInflater = LayoutInflater.from(view.getContext());
        int n8 = R$layout.view_video_item_load_more_hor;
        view = layoutInflater.inflate(n8, (ViewGroup)view, false);
        view.addOnAttachStateChangeListener(this);
        Intrinsics.e(view);
        return view;
    }
}

