package com.transsion.publish;

import android.content.Intent;

/* compiled from: source */
public final /* synthetic */ class l implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PublishService f59341a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Intent f59342b;

    public /* synthetic */ l(PublishService publishService, Intent intent) {
        this.f59341a = publishService;
        this.f59342b = intent;
    }

    public final void run() {
        PublishService.e(this.f59341a, this.f59342b);
    }
}
