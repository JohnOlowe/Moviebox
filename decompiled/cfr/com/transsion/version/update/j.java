/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.version.update;

import com.transsion.version.update.RemoteVersionInfo;
import com.transsion.version.update.UpdateVersionRequest;
import kotlin.jvm.functions.Function1;

public final class j
implements Function1 {
    public final /* synthetic */ String a;
    public final /* synthetic */ RemoteVersionInfo b;

    public /* synthetic */ j(String string2, RemoteVersionInfo remoteVersionInfo) {
        this.a = string2;
        this.b = remoteVersionInfo;
    }

    public final Object invoke(Object object) {
        String string2 = this.a;
        RemoteVersionInfo remoteVersionInfo = this.b;
        boolean bl = (Boolean)object;
        return UpdateVersionRequest.d(string2, remoteVersionInfo, bl);
    }
}

