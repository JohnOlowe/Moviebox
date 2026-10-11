/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.me.adapter;

import android.view.View;
import com.transsion.usercenter.me.adapter.u;
import com.transsion.usercenter.profile.bean.MineNovelItem;

public final class t
implements View.OnClickListener {
    public final /* synthetic */ MineNovelItem a;
    public final /* synthetic */ int b;

    public /* synthetic */ t(MineNovelItem mineNovelItem, int n8) {
        this.a = mineNovelItem;
        this.b = n8;
    }

    public final void onClick(View view) {
        MineNovelItem mineNovelItem = this.a;
        int n8 = this.b;
        u.A(mineNovelItem, n8, view);
    }
}

