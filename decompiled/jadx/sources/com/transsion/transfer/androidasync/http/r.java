package com.transsion.transfer.androidasync.http;

import com.transsion.transfer.androidasync.future.f;
import com.transsion.transfer.androidasync.future.z;
import com.transsion.transfer.androidasync.http.g;
import java.net.InetAddress;

/* compiled from: source */
public final /* synthetic */ class r implements z {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ t f67552a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f67553b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ g.a f67554c;

    public /* synthetic */ r(t tVar, int i11, g.a aVar) {
        this.f67552a = tVar;
        this.f67553b = i11;
        this.f67554c = aVar;
    }

    public final f then(Object obj) {
        return this.f67552a.s(this.f67553b, this.f67554c, (InetAddress) obj);
    }
}
