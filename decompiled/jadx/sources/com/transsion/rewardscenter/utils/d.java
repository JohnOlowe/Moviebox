package com.transsion.rewardscenter.utils;

import android.app.AlertDialog;
import android.view.View;
import com.transsion.rewardscenterapi.SkuPoint;
import com.transsion.rewardscenterapi.TopUpType;
import wp.a;

/* compiled from: source */
public final /* synthetic */ class d implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AlertDialog f60156a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ a f60157b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TopUpType f60158c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ SkuPoint f60159d;

    public /* synthetic */ d(AlertDialog alertDialog, a aVar, TopUpType topUpType, SkuPoint skuPoint) {
        this.f60156a = alertDialog;
        this.f60157b = aVar;
        this.f60158c = topUpType;
        this.f60159d = skuPoint;
    }

    public final void onClick(View view) {
        f.d(this.f60156a, this.f60157b, this.f60158c, this.f60159d, view);
    }
}
