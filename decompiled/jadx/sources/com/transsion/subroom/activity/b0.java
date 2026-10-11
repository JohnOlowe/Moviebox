package com.transsion.subroom.activity;

import android.view.View;
import kotlin.jvm.internal.Ref;

/* compiled from: source */
public final /* synthetic */ class b0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Ref.IntRef f66793a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ NotAvailableActivity f66794b;

    public /* synthetic */ b0(Ref.IntRef intRef, NotAvailableActivity notAvailableActivity) {
        this.f66793a = intRef;
        this.f66794b = notAvailableActivity;
    }

    public final void onClick(View view) {
        NotAvailableActivity.h0(this.f66793a, this.f66794b, view);
    }
}
