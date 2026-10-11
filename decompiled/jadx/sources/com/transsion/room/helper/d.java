package com.transsion.room.helper;

import com.google.android.gms.tasks.OnFailureListener;

/* compiled from: source */
public final /* synthetic */ class d implements OnFailureListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e f60476a;

    public /* synthetic */ d(e eVar) {
        this.f60476a = eVar;
    }

    public final void onFailure(Exception exc) {
        e.j(this.f60476a, exc);
    }
}
