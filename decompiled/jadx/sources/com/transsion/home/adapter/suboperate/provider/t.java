package com.transsion.home.adapter.suboperate.provider;

import android.view.View;
import com.transsion.home.bean.OperateItem;

/* compiled from: source */
public final /* synthetic */ class t implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OperateItem f53762a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SubFeedsSingleImageProvider f53763b;

    public /* synthetic */ t(OperateItem operateItem, SubFeedsSingleImageProvider subFeedsSingleImageProvider) {
        this.f53762a = operateItem;
        this.f53763b = subFeedsSingleImageProvider;
    }

    public final void onClick(View view) {
        SubFeedsSingleImageProvider.E(this.f53762a, this.f53763b, view);
    }
}
