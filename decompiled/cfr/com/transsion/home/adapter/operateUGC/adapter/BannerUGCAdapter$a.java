/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.operateUGC.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.transsion.home.R$id;
import kotlin.jvm.internal.Intrinsics;

public final class BannerUGCAdapter$a
extends RecyclerView$b0 {
    private final ImageView a;
    private final TextView b;

    public BannerUGCAdapter$a(View view) {
        Intrinsics.h(view, "itemView");
        super(view);
        int n8 = R$id.home_ugc_banner_item_image;
        Object object = view.findViewById(n8);
        String string2 = "findViewById(...)";
        Intrinsics.g(object, string2);
        object = (ImageView)object;
        this.a = object;
        n8 = R$id.home_ugc_banner_title;
        view = view.findViewById(n8);
        Intrinsics.g(view, string2);
        view = (TextView)view;
        this.b = view;
    }

    public final TextView f() {
        return this.b;
    }

    public final ImageView getImageView() {
        return this.a;
    }
}

