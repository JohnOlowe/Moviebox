/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.adapter.provider;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.shorttv.ui.adapter.provider.ShortTvFavoriteProvider;

public final class f
implements View.OnClickListener {
    public final /* synthetic */ BaseViewHolder a;

    public /* synthetic */ f(BaseViewHolder baseViewHolder) {
        this.a = baseViewHolder;
    }

    public final void onClick(View view) {
        ShortTvFavoriteProvider.A(this.a, view);
    }
}

