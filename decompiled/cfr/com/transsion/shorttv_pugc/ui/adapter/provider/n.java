/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.adapter.provider;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.shorttv_pugc.ui.adapter.provider.q;

public final class n
implements View.OnClickListener {
    public final /* synthetic */ BaseViewHolder a;

    public /* synthetic */ n(BaseViewHolder baseViewHolder) {
        this.a = baseViewHolder;
    }

    public final void onClick(View view) {
        q.y(this.a, view);
    }
}

