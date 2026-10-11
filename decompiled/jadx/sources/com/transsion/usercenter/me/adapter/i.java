package com.transsion.usercenter.me.adapter;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.usercenter.profile.bean.IconItemInfo;
import com.transsion.usercenter.profile.bean.MeItemInfo;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class i implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ IconItemInfo f69081a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ k f69082b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ MeItemInfo f69083c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ BaseViewHolder f69084d;

    public /* synthetic */ i(IconItemInfo iconItemInfo, k kVar, MeItemInfo meItemInfo, BaseViewHolder baseViewHolder) {
        this.f69081a = iconItemInfo;
        this.f69082b = kVar;
        this.f69083c = meItemInfo;
        this.f69084d = baseViewHolder;
    }

    public final Object invoke(Object obj) {
        return k.F(this.f69081a, this.f69082b, this.f69083c, this.f69084d, (View) obj);
    }
}
