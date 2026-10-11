package com.transsion.transfer.androidasync.http.server;

import com.transsion.transfer.androidasync.ByteBufferList;

/* compiled from: source */
public final /* synthetic */ class f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f67587a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ByteBufferList f67588b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f67589c;

    public /* synthetic */ f(k kVar, ByteBufferList byteBufferList, String str) {
        this.f67587a = kVar;
        this.f67588b = byteBufferList;
        this.f67589c = str;
    }

    public final void run() {
        this.f67587a.y(this.f67588b, this.f67589c);
    }
}
