/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.adapter.suboperate.provider.SubMyCourseProvider;

public final class i0
implements Runnable {
    public final /* synthetic */ BaseViewHolder a;
    public final /* synthetic */ View b;
    public final /* synthetic */ float c;

    public /* synthetic */ i0(BaseViewHolder baseViewHolder, View view, float f9) {
        this.a = baseViewHolder;
        this.b = view;
        this.c = f9;
    }

    public final void run() {
        BaseViewHolder baseViewHolder = this.a;
        View view = this.b;
        float f9 = this.c;
        SubMyCourseProvider.A(baseViewHolder, view, f9);
    }
}

