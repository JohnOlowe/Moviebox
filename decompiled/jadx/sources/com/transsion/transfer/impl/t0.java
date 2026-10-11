package com.transsion.transfer.impl;

import com.transsion.transfer.impl.TransferStatusActivity;

/* compiled from: source */
public final /* synthetic */ class t0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TransferStatusActivity f67954a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f67955b;

    public /* synthetic */ t0(TransferStatusActivity transferStatusActivity, String str) {
        this.f67954a = transferStatusActivity;
        this.f67955b = str;
    }

    public final void run() {
        TransferStatusActivity.g.d(this.f67954a, this.f67955b);
    }
}
