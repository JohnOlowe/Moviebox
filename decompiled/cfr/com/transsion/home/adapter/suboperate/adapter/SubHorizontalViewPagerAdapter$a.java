/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.transsion.home.R$id;
import com.transsnet.downloader.widget.DownloadView;
import kotlin.jvm.internal.Intrinsics;

public final class SubHorizontalViewPagerAdapter$a
extends RecyclerView$b0 {
    private final ImageView a;
    private final DownloadView b;
    private final TextView c;

    public SubHorizontalViewPagerAdapter$a(View view) {
        Intrinsics.h(view, "itemView");
        super(view);
        int n8 = R$id.home_sub_pager_item_image;
        Object object = view.findViewById(n8);
        String string2 = "findViewById(...)";
        Intrinsics.g(object, string2);
        object = (ImageView)object;
        this.a = object;
        n8 = R$id.sub_operation_banner_download;
        object = view.findViewById(n8);
        Intrinsics.g(object, string2);
        object = (DownloadView)object;
        this.b = object;
        n8 = R$id.sub_operation_banner_title;
        view = view.findViewById(n8);
        Intrinsics.g(view, string2);
        view = (TextView)view;
        this.c = view;
    }

    public final DownloadView f() {
        return this.b;
    }

    public final TextView g() {
        return this.c;
    }

    public final ImageView getImageView() {
        return this.a;
    }
}

