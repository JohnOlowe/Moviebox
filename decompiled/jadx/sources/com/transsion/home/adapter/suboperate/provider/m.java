package com.transsion.home.adapter.suboperate.provider;

import android.view.View;
import com.transsion.home.bean.OperateItem;

/* compiled from: source */
public final /* synthetic */ class m implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OperateItem f53740a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SubFeedsEducationProvider f53741b;

    public /* synthetic */ m(OperateItem operateItem, SubFeedsEducationProvider subFeedsEducationProvider) {
        this.f53740a = operateItem;
        this.f53741b = subFeedsEducationProvider;
    }

    public final void onClick(View view) {
        SubFeedsEducationProvider.D(this.f53740a, this.f53741b, view);
    }
}
