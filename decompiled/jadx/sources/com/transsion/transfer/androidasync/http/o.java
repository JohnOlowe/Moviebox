package com.transsion.transfer.androidasync.http;

import com.transsion.transfer.androidasync.future.f;
import com.transsion.transfer.androidasync.future.z;
import com.transsion.transfer.androidasync.http.g;
import java.net.InetAddress;

/* compiled from: source */
public final /* synthetic */ class o implements z {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ t f67541a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f67542b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ g.a f67543c;

    public /* synthetic */ o(t tVar, int i11, g.a aVar) {
        this.f67541a = tVar;
        this.f67542b = i11;
        this.f67543c = aVar;
    }

    public final f then(Object obj) {
        return this.f67541a.t(this.f67542b, this.f67543c, (InetAddress[]) obj);
    }
}
