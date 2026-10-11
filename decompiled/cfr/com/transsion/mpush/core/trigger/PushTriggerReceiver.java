/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.trigger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class PushTriggerReceiver
extends BroadcastReceiver {
    private final Function1 a;

    public PushTriggerReceiver() {
        this(null, 1, null);
    }

    public PushTriggerReceiver(Function1 function1) {
        this.a = function1;
    }

    public /* synthetic */ PushTriggerReceiver(Function1 function1, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            function1 = null;
        }
        this(function1);
    }

    public void onReceive(Context object, Intent object2) {
        String string2 = "context";
        Intrinsics.h(object, string2);
        Intrinsics.h(object2, "intent");
        object = ((Intent)object2).getAction();
        if (object != null && (object2 = this.a) != null) {
            object2.invoke(object);
        }
    }
}

