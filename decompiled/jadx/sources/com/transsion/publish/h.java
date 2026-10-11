package com.transsion.publish;

/* compiled from: source */
public final /* synthetic */ class h implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f59336a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PublishManager f59337b;

    public /* synthetic */ h(String str, PublishManager publishManager) {
        this.f59336a = str;
        this.f59337b = publishManager;
    }

    public final void run() {
        PublishManager.syncPost$lambda$26(this.f59336a, this.f59337b);
    }
}
