package com.transsion.shorttv.ui.adapter;

import android.view.View;
import com.transsion.shorttv.bean.AppointSubject;

/* compiled from: source */
public final /* synthetic */ class n implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ q f65346a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AppointSubject f65347b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f65348c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ boolean f65349d;

    public /* synthetic */ n(q qVar, AppointSubject appointSubject, int i11, boolean z10) {
        this.f65346a = qVar;
        this.f65347b = appointSubject;
        this.f65348c = i11;
        this.f65349d = z10;
    }

    public final void onClick(View view) {
        q.K1(this.f65346a, this.f65347b, this.f65348c, this.f65349d, view);
    }
}
