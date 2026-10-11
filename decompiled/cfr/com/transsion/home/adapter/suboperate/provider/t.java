/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import android.view.View;
import com.transsion.home.adapter.suboperate.provider.SubFeedsSingleImageProvider;
import com.transsion.home.bean.OperateItem;

public final class t
implements View.OnClickListener {
    public final /* synthetic */ OperateItem a;
    public final /* synthetic */ SubFeedsSingleImageProvider b;

    public /* synthetic */ t(OperateItem operateItem, SubFeedsSingleImageProvider subFeedsSingleImageProvider) {
        this.a = operateItem;
        this.b = subFeedsSingleImageProvider;
    }

    public final void onClick(View view) {
        OperateItem operateItem = this.a;
        SubFeedsSingleImageProvider subFeedsSingleImageProvider = this.b;
        SubFeedsSingleImageProvider.A(operateItem, subFeedsSingleImageProvider, view);
    }
}

