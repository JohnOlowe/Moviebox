/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.version.update;

import android.app.Activity;
import com.transsion.version.update.RemoteVersionInfo;
import com.transsion.version.update.UpdateVersionRequest;
import kotlin.jvm.functions.Function1;

public final class h
implements Function1 {
    public final /* synthetic */ UpdateVersionRequest a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ RemoteVersionInfo c;
    public final /* synthetic */ String d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ h(UpdateVersionRequest updateVersionRequest, Activity activity, RemoteVersionInfo remoteVersionInfo, String string2, boolean bl) {
        this.a = updateVersionRequest;
        this.b = activity;
        this.c = remoteVersionInfo;
        this.d = string2;
        this.e = bl;
    }

    public final Object invoke(Object object) {
        UpdateVersionRequest updateVersionRequest = this.a;
        Activity activity = this.b;
        RemoteVersionInfo remoteVersionInfo = this.c;
        String string2 = this.d;
        boolean bl = this.e;
        Object object2 = object;
        object2 = (String)object;
        return UpdateVersionRequest.a(updateVersionRequest, activity, remoteVersionInfo, string2, bl, (String)object2);
    }
}

