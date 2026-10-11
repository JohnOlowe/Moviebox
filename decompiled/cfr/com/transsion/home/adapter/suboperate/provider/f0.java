/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.adapter.suboperate.provider.SubMyCourseProvider;

public final class f0
implements View.OnClickListener {
    public final /* synthetic */ BaseViewHolder a;

    public /* synthetic */ f0(BaseViewHolder baseViewHolder) {
        this.a = baseViewHolder;
    }

    public final void onClick(View view) {
        SubMyCourseProvider.y(this.a, view);
    }
}

