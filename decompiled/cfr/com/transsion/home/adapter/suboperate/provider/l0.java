/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import android.view.View;
import com.transsion.home.adapter.suboperate.provider.SubRankListProvider;
import com.transsion.home.bean.OperateItem;

public final class l0
implements View.OnClickListener {
    public final /* synthetic */ OperateItem a;

    public /* synthetic */ l0(OperateItem operateItem) {
        this.a = operateItem;
    }

    public final void onClick(View view) {
        SubRankListProvider.z(this.a, view);
    }
}

