package com.transsion.shorttv.ui.adapter;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.shorttv.bean.AppointSubject;

/* compiled from: source */
public final /* synthetic */ class o implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f65350a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ q f65351b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ BaseViewHolder f65352c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ AppointSubject f65353d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f65354e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ boolean f65355f;

    public /* synthetic */ o(int i11, q qVar, BaseViewHolder baseViewHolder, AppointSubject appointSubject, int i12, boolean z10) {
        this.f65350a = i11;
        this.f65351b = qVar;
        this.f65352c = baseViewHolder;
        this.f65353d = appointSubject;
        this.f65354e = i12;
        this.f65355f = z10;
    }

    public final void onClick(View view) {
        q.T1(this.f65350a, this.f65351b, this.f65352c, this.f65353d, this.f65354e, this.f65355f, view);
    }
}
