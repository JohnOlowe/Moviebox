package com.transsion.home.adapter.trending.provider;

import android.view.View;
import com.transsion.home.bean.OperateItem;

/* compiled from: source */
public final /* synthetic */ class n implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p f53923a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OperateItem f53924b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f53925c;

    public /* synthetic */ n(p pVar, OperateItem operateItem, boolean z10) {
        this.f53923a = pVar;
        this.f53924b = operateItem;
        this.f53925c = z10;
    }

    public final void onClick(View view) {
        p.D(this.f53923a, this.f53924b, this.f53925c, view);
    }
}
