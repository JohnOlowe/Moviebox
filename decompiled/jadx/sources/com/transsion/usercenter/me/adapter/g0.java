package com.transsion.usercenter.me.adapter;

import android.view.View;
import com.transsion.usercenter.profile.bean.ButtonInfo;
import com.transsion.usercenter.profile.bean.MeItemInfo;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class g0 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ButtonInfo f69077a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ h0 f69078b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ MeItemInfo f69079c;

    public /* synthetic */ g0(ButtonInfo buttonInfo, h0 h0Var, MeItemInfo meItemInfo) {
        this.f69077a = buttonInfo;
        this.f69078b = h0Var;
        this.f69079c = meItemInfo;
    }

    public final Object invoke(Object obj) {
        return h0.A(this.f69077a, this.f69078b, this.f69079c, (View) obj);
    }
}
