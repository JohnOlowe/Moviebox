package com.transsion.payment.lib.strategy;

import android.app.Activity;
import com.android.billingclient.api.n;
import com.android.billingclient.api.s;
import com.transsion.payment.lib.b;
import java.util.List;

/* compiled from: source */
public final /* synthetic */ class f implements s {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f56716a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f56717b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ GoogleStrategy f56718c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ b f56719d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Activity f56720e;

    public /* synthetic */ f(boolean z10, String str, GoogleStrategy googleStrategy, b bVar, Activity activity) {
        this.f56716a = z10;
        this.f56717b = str;
        this.f56718c = googleStrategy;
        this.f56719d = bVar;
        this.f56720e = activity;
    }

    public final void a(n nVar, List list) {
        GoogleStrategy.H(this.f56716a, this.f56717b, this.f56718c, this.f56719d, this.f56720e, nVar, list);
    }
}
