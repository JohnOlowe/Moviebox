package com.transsion.home.adapter.suboperate.adapter;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.bean.AppointSubject;

/* compiled from: source */
public final /* synthetic */ class c implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f53590a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ e f53591b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ AppointSubject f53592c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ BaseViewHolder f53593d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f53594e;

    public /* synthetic */ c(int i11, e eVar, AppointSubject appointSubject, BaseViewHolder baseViewHolder, int i12) {
        this.f53590a = i11;
        this.f53591b = eVar;
        this.f53592c = appointSubject;
        this.f53593d = baseViewHolder;
        this.f53594e = i12;
    }

    public final void onClick(View view) {
        e.Q1(this.f53590a, this.f53591b, this.f53592c, this.f53593d, this.f53594e, view);
    }
}
