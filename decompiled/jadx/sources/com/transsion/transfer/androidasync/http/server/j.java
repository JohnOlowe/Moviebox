package com.transsion.transfer.androidasync.http.server;

import bv.a;
import java.io.InputStream;

/* compiled from: source */
public final /* synthetic */ class j implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f67594a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ InputStream f67595b;

    public /* synthetic */ j(k kVar, InputStream inputStream) {
        this.f67594a = kVar;
        this.f67595b = inputStream;
    }

    public final void g(Exception exc) {
        this.f67594a.z(this.f67595b, exc);
    }
}
