package com.transsion.shorttv_pugc.ui.adapter;

import android.view.View;
import com.transsion.shorttv_pugc.bean.AppointSubject;

/* compiled from: source */
public final /* synthetic */ class i implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n f66234a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AppointSubject f66235b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f66236c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ boolean f66237d;

    public /* synthetic */ i(n nVar, AppointSubject appointSubject, int i11, boolean z10) {
        this.f66234a = nVar;
        this.f66235b = appointSubject;
        this.f66236c = i11;
        this.f66237d = z10;
    }

    public final void onClick(View view) {
        n.K1(this.f66234a, this.f66235b, this.f66236c, this.f66237d, view);
    }
}
