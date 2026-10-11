/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import android.view.View;
import com.transsion.home.adapter.suboperate.provider.SubFeedsSingleImageProvider;
import com.transsion.home.bean.OperateItem;

public final class s
implements View.OnClickListener {
    public final /* synthetic */ OperateItem a;
    public final /* synthetic */ SubFeedsSingleImageProvider b;

    public /* synthetic */ s(OperateItem operateItem, SubFeedsSingleImageProvider subFeedsSingleImageProvider) {
        this.a = operateItem;
        this.b = subFeedsSingleImageProvider;
    }

    public final void onClick(View view) {
        OperateItem operateItem = this.a;
        SubFeedsSingleImageProvider subFeedsSingleImageProvider = this.b;
        SubFeedsSingleImageProvider.z(operateItem, subFeedsSingleImageProvider, view);
    }
}

