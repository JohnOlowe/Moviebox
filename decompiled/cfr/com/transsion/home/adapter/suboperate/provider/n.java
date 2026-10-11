/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import android.view.View;
import com.transsion.home.adapter.suboperate.provider.SubFeedsEducationProvider;
import com.transsion.home.bean.OperateItem;
import com.transsion.moviedetailapi.bean.Subject;

public final class n
implements View.OnClickListener {
    public final /* synthetic */ OperateItem a;
    public final /* synthetic */ Subject b;
    public final /* synthetic */ SubFeedsEducationProvider c;

    public /* synthetic */ n(OperateItem operateItem, Subject subject, SubFeedsEducationProvider subFeedsEducationProvider) {
        this.a = operateItem;
        this.b = subject;
        this.c = subFeedsEducationProvider;
    }

    public final void onClick(View view) {
        OperateItem operateItem = this.a;
        Subject subject = this.b;
        SubFeedsEducationProvider subFeedsEducationProvider = this.c;
        SubFeedsEducationProvider.y(operateItem, subject, subFeedsEducationProvider, view);
    }
}

