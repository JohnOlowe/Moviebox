/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.baseui.widget.BaseLoadMoreView;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.ui.view.q1;
import jg.c;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class PostListLoadMoreView
extends BaseLoadMoreView {
    private Function0 failClickCallback;

    public static /* synthetic */ void b(PostListLoadMoreView postListLoadMoreView, View view) {
        PostListLoadMoreView.getLoadFailView$lambda$1$lambda$0(postListLoadMoreView, view);
    }

    private static final void getLoadFailView$lambda$1$lambda$0(PostListLoadMoreView object, View view) {
        object = ((PostListLoadMoreView)object).failClickCallback;
        if (object != null) {
            object.invoke();
        }
    }

    public View getLoadFailView(BaseViewHolder object) {
        Intrinsics.h(object, "holder");
        View view = ((RecyclerView$b0)object).itemView;
        int n8 = R$id.ll_error;
        View view2 = view = view.findViewById(n8);
        view2 = (LinearLayout)view;
        int n9 = R$id.tv_err;
        TextView textView = (TextView)((BaseViewHolder)object).getView(n9);
        Object object2 = view2.getContext();
        int n10 = R$string.room_net_fail;
        object2 = ((Context)object2).getString(n10);
        textView.setText((CharSequence)object2);
        n9 = R$id.tv_err_tab;
        c.k(((BaseViewHolder)object).getView(n9));
        object = new q1(this);
        view2.setOnClickListener((View.OnClickListener)object);
        Intrinsics.g(view, "apply(...)");
        return view;
    }

    public View getRootView(ViewGroup view) {
        Intrinsics.h(view, "parent");
        LayoutInflater layoutInflater = LayoutInflater.from(view.getContext());
        int n8 = R$layout.view_post_item_load_more;
        view = layoutInflater.inflate(n8, (ViewGroup)view, false);
        view.addOnAttachStateChangeListener(this);
        Intrinsics.e(view);
        return view;
    }

    public final void setOnFailClickCallback(Function0 function0) {
        Intrinsics.h(function0, "callback");
        this.failClickCallback = function0;
    }
}

