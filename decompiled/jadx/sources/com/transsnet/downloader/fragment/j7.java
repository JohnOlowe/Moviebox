package com.transsnet.downloader.fragment;

/* compiled from: source */
public final /* synthetic */ class j7 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TransferInnerMainFragment f71302a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f71303b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f71304c;

    public /* synthetic */ j7(TransferInnerMainFragment transferInnerMainFragment, int i11, int i12) {
        this.f71302a = transferInnerMainFragment;
        this.f71303b = i11;
        this.f71304c = i12;
    }

    public final void run() {
        TransferInnerMainFragment$onStatusChange$1.d(this.f71302a, this.f71303b, this.f71304c);
    }
}
