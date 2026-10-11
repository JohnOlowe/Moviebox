package com.transsion.publish;

import android.content.Context;

/* compiled from: source */
public final /* synthetic */ class i implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PublishManager f59338a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f59339b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f59340c;

    public /* synthetic */ i(PublishManager publishManager, Context context, boolean z10) {
        this.f59338a = publishManager;
        this.f59339b = context;
        this.f59340c = z10;
    }

    public final void run() {
        PublishManager.startPost$lambda$3(this.f59338a, this.f59339b, this.f59340c);
    }
}
