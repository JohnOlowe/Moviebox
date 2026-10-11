/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.feature.activate;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.transsion.push.feature.activate.ActivatePushFeature;
import com.transsion.push.feature.activate.ActivatePushTestReceiver$a;
import kotlin.jvm.internal.Intrinsics;

public final class ActivatePushTestReceiver
extends BroadcastReceiver {
    public static final ActivatePushTestReceiver$a a;

    static {
        ActivatePushTestReceiver$a activatePushTestReceiver$a;
        a = activatePushTestReceiver$a = new ActivatePushTestReceiver$a(null);
    }

    public void onReceive(Context context, Intent object) {
        Intrinsics.h(context, "context");
        Intrinsics.h(object, "intent");
        object = ((Intent)object).getAction();
        String string2 = "com.transsion.push.test.TRIGGER_ACTIVATE";
        boolean bl = Intrinsics.c(object, string2);
        if (!bl) {
            return;
        }
        object = new ActivatePushFeature();
        ((ActivatePushFeature)object).init(context);
        ((ActivatePushFeature)object).onTrigger(4);
    }
}

