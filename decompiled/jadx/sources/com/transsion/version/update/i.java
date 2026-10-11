package com.transsion.version.update;

import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class i implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f69651a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RemoteVersionInfo f69652b;

    public /* synthetic */ i(String str, RemoteVersionInfo remoteVersionInfo) {
        this.f69651a = str;
        this.f69652b = remoteVersionInfo;
    }

    public final Object invoke(Object obj) {
        return UpdateVersionRequest.m(this.f69651a, this.f69652b, ((Boolean) obj).booleanValue());
    }
}
