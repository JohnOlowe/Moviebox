package com.transsion.usercenter.me.adapter;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.memberapi.MemberInfo;
import com.transsion.usercenter.profile.bean.MeItemInfo;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class c0 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f0 f69056a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MemberInfo f69057b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ BaseViewHolder f69058c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ MeItemInfo f69059d;

    public /* synthetic */ c0(f0 f0Var, MemberInfo memberInfo, BaseViewHolder baseViewHolder, MeItemInfo meItemInfo) {
        this.f69056a = f0Var;
        this.f69057b = memberInfo;
        this.f69058c = baseViewHolder;
        this.f69059d = meItemInfo;
    }

    public final Object invoke(Object obj) {
        return f0.C(this.f69056a, this.f69057b, this.f69058c, this.f69059d, (View) obj);
    }
}
