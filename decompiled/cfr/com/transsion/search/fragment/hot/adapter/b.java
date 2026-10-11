/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.hot.adapter;

import android.view.View;
import com.transsion.search.bean.GroupInfo;
import com.transsion.search.fragment.hot.adapter.c;

public final class b
implements View.OnClickListener {
    public final /* synthetic */ c a;
    public final /* synthetic */ GroupInfo b;

    public /* synthetic */ b(c c9, GroupInfo groupInfo) {
        this.a = c9;
        this.b = groupInfo;
    }

    public final void onClick(View view) {
        c c9 = this.a;
        GroupInfo groupInfo = this.b;
        c.B1(c9, groupInfo, view);
    }
}

