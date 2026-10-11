/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.widget;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.transsion.baseui.widget.BaseLoadMoreView;
import com.transsnet.downloader.R$layout;
import kotlin.jvm.internal.Intrinsics;

public final class DownloadResLoadMoreView
extends BaseLoadMoreView {
    public View getRootView(ViewGroup view) {
        Intrinsics.h(view, "parent");
        LayoutInflater layoutInflater = LayoutInflater.from(view.getContext());
        int n8 = R$layout.view_download_res_load_more;
        view = layoutInflater.inflate(n8, (ViewGroup)view, false);
        view.addOnAttachStateChangeListener(this);
        Intrinsics.e(view);
        return view;
    }
}

