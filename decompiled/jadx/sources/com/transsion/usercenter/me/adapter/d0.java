package com.transsion.usercenter.me.adapter;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.memberapi.MemberInfo;
import com.transsion.usercenter.profile.bean.MeItemInfo;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class d0 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f0 f69061a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MemberInfo f69062b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ BaseViewHolder f69063c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ MeItemInfo f69064d;

    public /* synthetic */ d0(f0 f0Var, MemberInfo memberInfo, BaseViewHolder baseViewHolder, MeItemInfo meItemInfo) {
        this.f69061a = f0Var;
        this.f69062b = memberInfo;
        this.f69063c = baseViewHolder;
        this.f69064d = meItemInfo;
    }

    public final Object invoke(Object obj) {
        return f0.D(this.f69061a, this.f69062b, this.f69063c, this.f69064d, (View) obj);
    }
}
