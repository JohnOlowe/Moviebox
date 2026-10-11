package com.transsion.home.adapter.suboperate.provider;

import android.view.View;
import com.transsion.home.bean.OperateItem;

/* compiled from: source */
public final /* synthetic */ class s implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OperateItem f53760a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SubFeedsSingleImageProvider f53761b;

    public /* synthetic */ s(OperateItem operateItem, SubFeedsSingleImageProvider subFeedsSingleImageProvider) {
        this.f53760a = operateItem;
        this.f53761b = subFeedsSingleImageProvider;
    }

    public final void onClick(View view) {
        SubFeedsSingleImageProvider.D(this.f53760a, this.f53761b, view);
    }
}
