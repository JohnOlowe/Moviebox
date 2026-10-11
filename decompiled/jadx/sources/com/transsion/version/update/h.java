package com.transsion.version.update;

import android.app.Activity;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class h implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ UpdateVersionRequest f69646a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Activity f69647b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ RemoteVersionInfo f69648c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f69649d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ boolean f69650e;

    public /* synthetic */ h(UpdateVersionRequest updateVersionRequest, Activity activity, RemoteVersionInfo remoteVersionInfo, String str, boolean z10) {
        this.f69646a = updateVersionRequest;
        this.f69647b = activity;
        this.f69648c = remoteVersionInfo;
        this.f69649d = str;
        this.f69650e = z10;
    }

    public final Object invoke(Object obj) {
        return UpdateVersionRequest.p(this.f69646a, this.f69647b, this.f69648c, this.f69649d, this.f69650e, (String) obj);
    }
}
