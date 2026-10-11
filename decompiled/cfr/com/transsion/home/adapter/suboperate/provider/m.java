/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import android.view.View;
import com.transsion.home.adapter.suboperate.provider.SubFeedsEducationProvider;
import com.transsion.home.bean.OperateItem;

public final class m
implements View.OnClickListener {
    public final /* synthetic */ OperateItem a;
    public final /* synthetic */ SubFeedsEducationProvider b;

    public /* synthetic */ m(OperateItem operateItem, SubFeedsEducationProvider subFeedsEducationProvider) {
        this.a = operateItem;
        this.b = subFeedsEducationProvider;
    }

    public final void onClick(View view) {
        OperateItem operateItem = this.a;
        SubFeedsEducationProvider subFeedsEducationProvider = this.b;
        SubFeedsEducationProvider.z(operateItem, subFeedsEducationProvider, view);
    }
}

