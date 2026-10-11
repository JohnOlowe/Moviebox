package com.transsnet.login.phone;

import android.view.View;
import com.transsion.fissionapi.IFissionProvider;

/* compiled from: source */
public final /* synthetic */ class h1 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ IFissionProvider f72451a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ LoginSetPwdActivity f72452b;

    public /* synthetic */ h1(IFissionProvider iFissionProvider, LoginSetPwdActivity loginSetPwdActivity) {
        this.f72451a = iFissionProvider;
        this.f72452b = loginSetPwdActivity;
    }

    public final void onClick(View view) {
        LoginSetPwdActivity.v0(this.f72451a, this.f72452b, view);
    }
}
