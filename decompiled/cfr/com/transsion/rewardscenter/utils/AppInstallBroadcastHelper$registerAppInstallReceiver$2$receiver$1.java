/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class AppInstallBroadcastHelper$registerAppInstallReceiver$2$receiver$1
extends BroadcastReceiver {
    final /* synthetic */ Function1 a;

    AppInstallBroadcastHelper$registerAppInstallReceiver$2$receiver$1(Function1 function1) {
        this.a = function1;
    }

    public void onReceive(Context object, Intent object2) {
        Intrinsics.h(object, "context");
        Intrinsics.h(object2, "intent");
        object = ((Intent)object2).getAction();
        String string2 = "android.intent.action.PACKAGE_ADDED";
        boolean bl = Intrinsics.c(object, string2);
        if (bl || (bl = Intrinsics.c(object = ((Intent)object2).getAction(), string2 = "android.intent.action.PACKAGE_REPLACED"))) {
            object = ((Intent)object2).getData();
            if (object != null) {
                object = ((Uri)object).getSchemeSpecificPart();
            } else {
                bl = false;
                object = null;
            }
            if (object != null) {
                object2 = this.a;
                object2.invoke(object);
            }
        }
    }
}

