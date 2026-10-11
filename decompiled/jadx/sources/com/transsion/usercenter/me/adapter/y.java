package com.transsion.usercenter.me.adapter;

import android.view.View;
import com.transsnet.loginapi.bean.UserInfo;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class y implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ UserInfo f69118a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ b0 f69119b;

    public /* synthetic */ y(UserInfo userInfo, b0 b0Var) {
        this.f69118a = userInfo;
        this.f69119b = b0Var;
    }

    public final Object invoke(Object obj) {
        return b0.F(this.f69118a, this.f69119b, (View) obj);
    }
}
