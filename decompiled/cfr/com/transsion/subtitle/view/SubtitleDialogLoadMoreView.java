/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.transsion.baseui.widget.BaseLoadMoreView;
import com.transsion.subtitle.R$layout;
import kotlin.jvm.internal.Intrinsics;

public final class SubtitleDialogLoadMoreView
extends BaseLoadMoreView {
    public View getRootView(ViewGroup view) {
        Intrinsics.h(view, "parent");
        LayoutInflater layoutInflater = LayoutInflater.from(view.getContext());
        int n8 = R$layout.item_subtitle_dialog_load_more;
        view = layoutInflater.inflate(n8, (ViewGroup)view, false);
        view.addOnAttachStateChangeListener(this);
        Intrinsics.e(view);
        return view;
    }
}

