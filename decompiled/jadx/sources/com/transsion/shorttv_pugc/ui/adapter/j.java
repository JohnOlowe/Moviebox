package com.transsion.shorttv_pugc.ui.adapter;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.shorttv_pugc.bean.AppointSubject;

/* compiled from: source */
public final /* synthetic */ class j implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f66238a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ n f66239b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ BaseViewHolder f66240c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ AppointSubject f66241d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f66242e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ boolean f66243f;

    public /* synthetic */ j(int i11, n nVar, BaseViewHolder baseViewHolder, AppointSubject appointSubject, int i12, boolean z10) {
        this.f66238a = i11;
        this.f66239b = nVar;
        this.f66240c = baseViewHolder;
        this.f66241d = appointSubject;
        this.f66242e = i12;
        this.f66243f = z10;
    }

    public final void onClick(View view) {
        n.T1(this.f66238a, this.f66239b, this.f66240c, this.f66241d, this.f66242e, this.f66243f, view);
    }
}
