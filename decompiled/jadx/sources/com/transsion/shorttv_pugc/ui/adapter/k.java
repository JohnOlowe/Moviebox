package com.transsion.shorttv_pugc.ui.adapter;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.shorttv_pugc.bean.AppointSubject;

/* compiled from: source */
public final /* synthetic */ class k implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f66244a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ n f66245b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ BaseViewHolder f66246c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ AppointSubject f66247d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f66248e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ boolean f66249f;

    public /* synthetic */ k(int i11, n nVar, BaseViewHolder baseViewHolder, AppointSubject appointSubject, int i12, boolean z10) {
        this.f66244a = i11;
        this.f66245b = nVar;
        this.f66246c = baseViewHolder;
        this.f66247d = appointSubject;
        this.f66248e = i12;
        this.f66249f = z10;
    }

    public final void onClick(View view) {
        n.U1(this.f66244a, this.f66245b, this.f66246c, this.f66247d, this.f66248e, this.f66249f, view);
    }
}
