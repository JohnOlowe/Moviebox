package com.transsion.home.adapter.trending.provider;

import android.view.View;
import com.transsion.home.bean.OperateItem;

/* compiled from: source */
public final /* synthetic */ class m implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p f53919a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OperateItem f53920b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f53921c;

    public /* synthetic */ m(p pVar, OperateItem operateItem, boolean z10) {
        this.f53919a = pVar;
        this.f53920b = operateItem;
        this.f53921c = z10;
    }

    public final void onClick(View view) {
        p.C(this.f53919a, this.f53920b, this.f53921c, view);
    }
}
