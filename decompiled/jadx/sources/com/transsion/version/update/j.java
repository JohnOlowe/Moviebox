package com.transsion.version.update;

import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class j implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f69653a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RemoteVersionInfo f69654b;

    public /* synthetic */ j(String str, RemoteVersionInfo remoteVersionInfo) {
        this.f69653a = str;
        this.f69654b = remoteVersionInfo;
    }

    public final Object invoke(Object obj) {
        return UpdateVersionRequest.n(this.f69653a, this.f69654b, ((Boolean) obj).booleanValue());
    }
}
