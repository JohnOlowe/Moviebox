package com.transsion.usercenter.me.adapter;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.usercenter.profile.bean.MeItemInfo;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class e0 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f0 f69065a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BaseViewHolder f69066b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ MeItemInfo f69067c;

    public /* synthetic */ e0(f0 f0Var, BaseViewHolder baseViewHolder, MeItemInfo meItemInfo) {
        this.f69065a = f0Var;
        this.f69066b = baseViewHolder;
        this.f69067c = meItemInfo;
    }

    public final Object invoke(Object obj) {
        return f0.E(this.f69065a, this.f69066b, this.f69067c, (View) obj);
    }
}
