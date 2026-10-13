package com.transsion.subroom.activity;

import android.view.View;
import kotlin.jvm.internal.Ref;

/* compiled from: source */
public final /* synthetic */ class b0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Ref.IntRef a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ NotAvailableActivity b;

    public /* synthetic */ b0(Ref.IntRef intRef, NotAvailableActivity notAvailableActivity) {
        this.a = intRef;
        this.b = notAvailableActivity;
    }

    public final void onClick(View view) {
        NotAvailableActivity.h0(this.a, this.b, view);
    }
}
