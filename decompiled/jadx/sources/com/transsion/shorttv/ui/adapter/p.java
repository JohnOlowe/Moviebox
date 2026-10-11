package com.transsion.shorttv.ui.adapter;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.shorttv.bean.AppointSubject;

/* compiled from: source */
public final /* synthetic */ class p implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f65356a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ q f65357b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ BaseViewHolder f65358c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ AppointSubject f65359d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f65360e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ boolean f65361f;

    public /* synthetic */ p(int i11, q qVar, BaseViewHolder baseViewHolder, AppointSubject appointSubject, int i12, boolean z10) {
        this.f65356a = i11;
        this.f65357b = qVar;
        this.f65358c = baseViewHolder;
        this.f65359d = appointSubject;
        this.f65360e = i12;
        this.f65361f = z10;
    }

    public final void onClick(View view) {
        q.U1(this.f65356a, this.f65357b, this.f65358c, this.f65359d, this.f65360e, this.f65361f, view);
    }
}
