package com.transsion.home.adapter.suboperate.provider;

import android.view.View;
import com.transsion.home.bean.OperateItem;
import com.transsion.moviedetailapi.bean.Subject;

/* compiled from: source */
public final /* synthetic */ class n implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OperateItem f53745a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Subject f53746b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ SubFeedsEducationProvider f53747c;

    public /* synthetic */ n(OperateItem operateItem, Subject subject, SubFeedsEducationProvider subFeedsEducationProvider) {
        this.f53745a = operateItem;
        this.f53746b = subject;
        this.f53747c = subFeedsEducationProvider;
    }

    public final void onClick(View view) {
        SubFeedsEducationProvider.E(this.f53745a, this.f53746b, this.f53747c, view);
    }
}
