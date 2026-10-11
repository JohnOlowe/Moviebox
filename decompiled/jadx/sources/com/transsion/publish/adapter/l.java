package com.transsion.publish.adapter;

import android.view.View;
import kotlin.jvm.internal.Ref;

/* compiled from: source */
public final /* synthetic */ class l implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r f59288a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f59289b;

    public /* synthetic */ l(r rVar, Ref.ObjectRef objectRef) {
        this.f59288a = rVar;
        this.f59289b = objectRef;
    }

    public final void onClick(View view) {
        r.y(this.f59288a, this.f59289b, view);
    }
}
