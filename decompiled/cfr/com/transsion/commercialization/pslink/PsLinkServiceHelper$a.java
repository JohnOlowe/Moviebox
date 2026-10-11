/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.pslink;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.transsion.commercialization.pslink.PsLinkInstallReceiver;
import com.transsion.commercialization.pslink.PsLinkServiceHelper;
import com.transsion.commercialization.pslink.a;
import kotlin.jvm.internal.Intrinsics;

public final class PsLinkServiceHelper$a
implements ServiceConnection {
    PsLinkServiceHelper$a() {
    }

    public void onServiceConnected(ComponentName object, IBinder iBinder) {
        Intrinsics.h(object, "componentName");
        Intrinsics.h(iBinder, "iBinder");
        a a9 = a.a;
        PsLinkServiceHelper psLinkServiceHelper = PsLinkServiceHelper.a;
        String string2 = PsLinkServiceHelper.a(psLinkServiceHelper);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> onServiceConnected() --> \u8fde\u63a5\u6210\u529f --> componentName = ");
        stringBuilder.append(object);
        object = stringBuilder.toString();
        a9.a((String)object);
        PsLinkServiceHelper.d(psLinkServiceHelper, iBinder);
    }

    public void onServiceDisconnected(ComponentName object) {
        Intrinsics.h(object, "componentName");
        a a9 = a.a;
        String string2 = PsLinkServiceHelper.a(PsLinkServiceHelper.a);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> onServiceDisconnected() --> \u65ad\u5f00\u8fde\u63a5 --> componentName = ");
        stringBuilder.append(object);
        object = stringBuilder.toString();
        a9.b((String)object);
        PsLinkServiceHelper.f(null);
        PsLinkInstallReceiver.a.d();
    }
}

