/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.trigger;

import com.transsion.mpush.core.trigger.PushTriggerManager;
import kotlin.jvm.functions.Function1;

public final class c
implements Function1 {
    public final Object invoke(Object object) {
        return PushTriggerManager.a((String)object);
    }
}

