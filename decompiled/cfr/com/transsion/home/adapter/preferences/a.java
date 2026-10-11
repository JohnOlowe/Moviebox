/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.preferences;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.adapter.preferences.b;
import com.transsion.home.bean.HomePreferencesContentItem;

public final class a
implements View.OnClickListener {
    public final /* synthetic */ b a;
    public final /* synthetic */ HomePreferencesContentItem b;
    public final /* synthetic */ BaseViewHolder c;

    public /* synthetic */ a(b b9, HomePreferencesContentItem homePreferencesContentItem, BaseViewHolder baseViewHolder) {
        this.a = b9;
        this.b = homePreferencesContentItem;
        this.c = baseViewHolder;
    }

    public final void onClick(View view) {
        b b9 = this.a;
        HomePreferencesContentItem homePreferencesContentItem = this.b;
        BaseViewHolder baseViewHolder = this.c;
        com.transsion.home.adapter.preferences.b.B1(b9, homePreferencesContentItem, baseViewHolder, view);
    }
}

